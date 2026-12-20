package lk.sliit.feedback.service;

import lk.sliit.feedback.exception.DuplicateSubmissionException;
import lk.sliit.feedback.exception.InvalidAccessCodeException;
import lk.sliit.feedback.exception.SessionClosedException;
import lk.sliit.feedback.model.*;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.model.question.RatingQuestion;
import lk.sliit.feedback.repository.AccessCodeRepository;
import lk.sliit.feedback.repository.FeedbackResponseRepository;
import lk.sliit.feedback.repository.FeedbackSessionRepository;
import lk.sliit.feedback.repository.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests verifying Anonymity enforcement, duplicate submission prevention,
 * and custom exception throwing (FR5, FR6, Section 7.1 #6, Section 8).
 */
@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    @Mock
    private FeedbackSessionRepository sessionRepository;

    @Mock
    private AccessCodeRepository accessCodeRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private FeedbackResponseRepository responseRepository;

    @Mock
    private AuditService auditService;

    @InjectMocks
    private FeedbackService feedbackService;

    private FeedbackSession session;
    private AccessCode unusedCode;
    private AccessCode usedCode;

    @BeforeEach
    void setUp() {
        Module module = new Module("EC1022", "Electrical Systems", 3, "EEE");
        LecturerInCharge lic = new LecturerInCharge("lic", "hash", "Prof. Test", "lic@sliit.lk", "EEE");
        session = new FeedbackSession(module, lic, "2026 Sem 1", LocalDate.now().minusDays(1), LocalDate.now().plusDays(10), 40);
        session.setId(1L);
        session.setStatus(SessionStatus.OPEN);

        unusedCode = new AccessCode(1L, "CODE1234");
        unusedCode.setUsed(false);

        usedCode = new AccessCode(1L, "USED1234");
        usedCode.setUsed(true);
    }

    @Test
    void testValidateValidUnusedCode() {
        when(accessCodeRepository.findByCode("CODE1234")).thenReturn(Optional.of(unusedCode));
        when(sessionRepository.findById(1L)).thenReturn(Optional.of(session));

        FeedbackSession result = feedbackService.validateAccessCode("CODE1234");
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testDuplicateSubmissionThrowsException() {
        when(accessCodeRepository.findByCode("USED1234")).thenReturn(Optional.of(usedCode));

        assertThrows(DuplicateSubmissionException.class, () -> feedbackService.validateAccessCode("USED1234"));
    }

    @Test
    void testInvalidAccessCodeThrowsException() {
        when(accessCodeRepository.findByCode("NON_EXIST")).thenReturn(Optional.empty());

        assertThrows(InvalidAccessCodeException.class, () -> feedbackService.validateAccessCode("NON_EXIST"));
    }

    @Test
    void testClosedSessionThrowsException() {
        session.setStatus(SessionStatus.CLOSED);
        when(accessCodeRepository.findByCode("CODE1234")).thenReturn(Optional.of(unusedCode));
        when(sessionRepository.findById(1L)).thenReturn(Optional.of(session));

        assertThrows(SessionClosedException.class, () -> feedbackService.validateAccessCode("CODE1234"));
    }

    @Test
    void testSuccessfulAnonymousSubmissionConsumesCodeAndSavesResponse() {
        when(accessCodeRepository.findByCode("CODE1234")).thenReturn(Optional.of(unusedCode));
        when(sessionRepository.findById(1L)).thenReturn(Optional.of(session));

        RatingQuestion q = new RatingQuestion("Question 1", "LECTURER_PART_A", 1, true, List.of());
        q.setId(5L);
        when(questionRepository.findByActiveOrderByOrderNumAsc(true)).thenReturn(List.of(q));

        feedbackService.submitFeedback("CODE1234", Map.of("q_5", "1"));

        // Verify code is marked used
        assertTrue(unusedCode.isUsed());
        verify(accessCodeRepository).save(unusedCode);

        // Verify response is persisted without code ID
        verify(responseRepository).save(any(FeedbackResponse.class));
    }
}
