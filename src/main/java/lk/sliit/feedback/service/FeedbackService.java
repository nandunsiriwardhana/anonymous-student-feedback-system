package lk.sliit.feedback.service;

import lk.sliit.feedback.exception.DuplicateSubmissionException;
import lk.sliit.feedback.exception.InvalidAccessCodeException;
import lk.sliit.feedback.exception.SessionClosedException;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.*;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.repository.AccessCodeRepository;
import lk.sliit.feedback.repository.FeedbackResponseRepository;
import lk.sliit.feedback.repository.FeedbackSessionRepository;
import lk.sliit.feedback.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Service for handling Student Anonymous Feedback submission.
 * Enforces strict anonymity and single-use token invalidation (FR5, FR6, Section 8).
 */
@Service
public class FeedbackService {

    private final FeedbackSessionRepository sessionRepository;
    private final AccessCodeRepository accessCodeRepository;
    private final QuestionRepository questionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final AuditService auditService;

    public FeedbackService(FeedbackSessionRepository sessionRepository,
                           AccessCodeRepository accessCodeRepository,
                           QuestionRepository questionRepository,
                           FeedbackResponseRepository responseRepository,
                           AuditService auditService) {
        this.sessionRepository = sessionRepository;
        this.accessCodeRepository = accessCodeRepository;
        this.questionRepository = questionRepository;
        this.responseRepository = responseRepository;
        this.auditService = auditService;
    }

    /**
     * Validates an access code and returns the active session if valid and unused.
     */
    public FeedbackSession validateAccessCode(String codeString) {
        if (codeString == null || codeString.trim().isEmpty()) {
            throw new InvalidAccessCodeException("Please enter a valid access code.");
        }

        AccessCode code = accessCodeRepository.findByCode(codeString.trim())
                .orElseThrow(() -> new InvalidAccessCodeException("The access code entered is invalid or does not exist."));

        if (code.isUsed()) {
            throw new DuplicateSubmissionException("This access code has already been used. Each code can only be submitted once.");
        }

        FeedbackSession session = sessionRepository.findById(code.getSessionId())
                .orElseThrow(() -> new InvalidAccessCodeException("Associated feedback session not found."));

        if (!session.isOpen()) {
            throw new SessionClosedException("This feedback session is currently closed.");
        }

        return session;
    }

    /**
     * Submits anonymous feedback responses.
     * Marks access code as used, and saves response in a separate table with NO reference to code!
     */
    @Transactional
    public void submitFeedback(String codeString, Map<String, String> answersMap) {
        AccessCode code = accessCodeRepository.findByCode(codeString.trim())
                .orElseThrow(() -> new InvalidAccessCodeException("Invalid access code"));

        if (code.isUsed()) {
            throw new DuplicateSubmissionException("Duplicate submission attempted: Code has already been consumed.");
        }

        FeedbackSession session = sessionRepository.findById(code.getSessionId())
                .orElseThrow(() -> new SessionClosedException("Session not found"));

        if (!session.isOpen()) {
            throw new SessionClosedException("Session is closed for submissions.");
        }

        // 1. Consume the access code
        code.setUsed(true);
        code.setUsedAt(LocalDateTime.now());
        accessCodeRepository.save(code);

        // 2. Create the completely anonymous response (NO code reference, NO IP, NO timestamp with time)
        FeedbackResponse response = new FeedbackResponse(session.getId());

        List<Question> activeQuestions = questionRepository.findByActiveOrderByOrderNumAsc(true);
        for (Question q : activeQuestions) {
            String submittedValue = answersMap.get("q_" + q.getId());
            if (submittedValue != null && !submittedValue.trim().isEmpty()) {
                Answer answer = new Answer(
                        q.getId(),
                        q.getQuestionText(),
                        q.getType(),
                        q.getSection(),
                        submittedValue.trim()
                );
                response.addAnswer(answer);
            }
        }

        responseRepository.save(response);

        // Audit log records ONLY aggregate count without identifying student
        auditService.logAction("ANONYMOUS_STUDENT", "FEEDBACK_SUBMITTED",
                "Anonymous response recorded for Session " + session.getId() + " (" + session.getModule().getCode() + ")");
    }

    public List<Question> getActiveQuestions() {
        return questionRepository.findByActiveOrderByOrderNumAsc(true);
    }
}
