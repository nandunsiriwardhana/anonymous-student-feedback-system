package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.exception.InsufficientResponsesException;
import lk.sliit.feedback.model.AccessCode;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.LecturerInCharge;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.model.SessionStatus;
import lk.sliit.feedback.model.User;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileOutputStream;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service for administrative tasks (FR7, FR8, FR9, FR10, FR15).
 */
@Service
public class AdminService {

    private final FeedbackSessionRepository sessionRepository;
    private final ModuleRepository moduleRepository;
    private final UserRepository userRepository;
    private final AccessCodeRepository accessCodeRepository;
    private final QuestionRepository questionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final ReportRepository reportRepository;
    private final AnalysisStrategy analysisStrategy;
    private final PdfReportGenerator pdfReportGenerator;
    private final AuditService auditService;

    @Value("${feedback.report.storage-dir:./reports}")
    private String reportStorageDir;

    public AdminService(FeedbackSessionRepository sessionRepository,
                        ModuleRepository moduleRepository,
                        UserRepository userRepository,
                        AccessCodeRepository accessCodeRepository,
                        QuestionRepository questionRepository,
                        FeedbackResponseRepository responseRepository,
                        ReportRepository reportRepository,
                        AnalysisStrategy analysisStrategy,
                        PdfReportGenerator pdfReportGenerator,
                        AuditService auditService) {
        this.sessionRepository = sessionRepository;
        this.moduleRepository = moduleRepository;
        this.userRepository = userRepository;
        this.accessCodeRepository = accessCodeRepository;
        this.questionRepository = questionRepository;
        this.responseRepository = responseRepository;
        this.reportRepository = reportRepository;
        this.analysisStrategy = analysisStrategy;
        this.pdfReportGenerator = pdfReportGenerator;
        this.auditService = auditService;
    }

    /**
     * Creates a new feedback session (FR7).
     */
    public FeedbackSession createSession(Long moduleId, Long lecturerId, String semester, int enrolledStudents) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new IllegalArgumentException("Module not found: " + moduleId));
        User user = userRepository.findById(lecturerId)
                .orElseThrow(() -> new IllegalArgumentException("Lecturer not found: " + lecturerId));
        if (!(user instanceof LecturerInCharge)) {
            throw new IllegalArgumentException("Selected user is not an LIC");
        }
        LecturerInCharge lic = (LecturerInCharge) user;

        FeedbackSession session = new FeedbackSession();
        session.setModule(module);
        session.setLecturer(lic);
        session.setSemester(semester);
        session.setEnrolledStudents(enrolledStudents);
        session.setStatus(SessionStatus.OPEN);

        session = sessionRepository.save(session);
        auditService.logAction("ADMIN", "SESSION_CREATED",
                "Created session ID " + session.getId() + " for " + module.getCode() + " with LIC " + lic.getFullName());
        return session;
    }

    /**
     * Generates a batch of unique single-use access codes for a session (FR9, Section 8).
     */
    @Transactional
    public List<String> generateAccessCodes(Long sessionId, int count) {
        FeedbackSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found: " + sessionId));

        SecureRandom random = new SecureRandom();
        String characters = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"; // readable chars without ambiguous 0/O 1/I
        List<String> generatedCodes = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            StringBuilder sb = new StringBuilder(8);
            for (int c = 0; c < 8; c++) {
                sb.append(characters.charAt(random.nextInt(characters.length())));
            }
            String codeStr = sb.toString();
            AccessCode accessCode = new AccessCode(sessionId, codeStr);
            accessCodeRepository.save(accessCode);
            generatedCodes.add(codeStr);
        }

        auditService.logAction("ADMIN", "ACCESS_CODES_GENERATED",
                "Generated " + count + " access codes for Session ID " + sessionId);
        return generatedCodes;
    }

    /**
     * Manually closes a session and initiates report compilation (FR9, FR11, FR15, FR16).
     */
    @Transactional
    public Report closeSessionAndGenerateReport(Long sessionId) {
        FeedbackSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found: " + sessionId));

        session.setStatus(SessionStatus.CLOSED);
        sessionRepository.save(session);

        long responseCount = responseRepository.countBySessionId(sessionId);

        // Enforce FR15: Minimum response threshold to protect anonymity
        if (responseCount < session.getMinimumResponseThreshold()) {
            auditService.logAction("ADMIN", "REPORT_THRESHOLD_ALERT",
                    "Session " + sessionId + " received only " + responseCount +
                    " responses (below threshold " + session.getMinimumResponseThreshold() + "). Report refused.");
            throw new InsufficientResponsesException((int) responseCount, session.getMinimumResponseThreshold());
        }

        List<FeedbackResponse> responses = responseRepository.findBySessionId(sessionId);
        List<Question> questions = questionRepository.findByActiveOrderByOrderNumAsc(true);

        // Perform statistical analysis using Strategy Pattern
        AnalysisResult analysis = analysisStrategy.analyze(session, questions, responses);

        // Create or update Report entity
        Report report = reportRepository.findBySessionId(sessionId).orElse(new Report());
        report.setSessionId(sessionId);
        report.setModuleCode(session.getModule().getCode());
        report.setModuleName(session.getModule().getName());
        report.setLecturerName(session.getLecturer().getFullName());
        report.setLecturerEmail(session.getLecturer().getEmail());
        report.setSemester(session.getSemester());
        report.setTotalEnrolled(session.getEnrolledStudents());
        report.setTotalResponses((int) responseCount);
        report.setResponseRate(analysis.getResponseRate());
        report.setOverallScore(analysis.getOverallScore());
        report.setStatus(ReportStatus.PENDING_APPROVAL); // Ready for Dean review (FR16)
        report.setGeneratedDate(LocalDateTime.now());

        // Save PDF to report drive
        try {
            File dir = new File(reportStorageDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String pdfFileName = "Report_" + session.getModule().getCode() + "_" + session.getId() + ".pdf";
            File pdfFile = new File(dir, pdfFileName);
            try (FileOutputStream fos = new FileOutputStream(pdfFile)) {
                pdfReportGenerator.generateReport(report, analysis, fos);
            }
            report.setPdfFilePath(pdfFile.getAbsolutePath());
        } catch (Exception e) {
            throw new RuntimeException("Error rendering PDF report: " + e.getMessage(), e);
        }

        report = reportRepository.save(report);

        auditService.logAction("ADMIN", "REPORT_GENERATED",
                "Generated report ID " + report.getId() + " for Session " + sessionId + " - Status: PENDING_APPROVAL");
        return report;
    }

    public List<FeedbackSession> getAllSessions() {
        return sessionRepository.findAll();
    }

    public List<Module> getAllModules() {
        return moduleRepository.findAll();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<AccessCode> getAccessCodesForSession(Long sessionId) {
        return accessCodeRepository.findBySessionId(sessionId);
    }
}
