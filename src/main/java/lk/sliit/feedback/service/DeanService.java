package lk.sliit.feedback.service;

import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.repository.FeedbackResponseRepository;
import lk.sliit.feedback.repository.FeedbackSessionRepository;
import lk.sliit.feedback.repository.QuestionRepository;
import lk.sliit.feedback.repository.ReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.List;

/**
 * Service for Dean review and approval workflow (FR16, FR17, FR18, FR20).
 */
@Service
public class DeanService {

    private final ReportRepository reportRepository;
    private final FeedbackSessionRepository sessionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final QuestionRepository questionRepository;
    private final AnalysisStrategy analysisStrategy;
    private final PdfReportGenerator pdfReportGenerator;
    private final NotificationService notificationService;
    private final AuditService auditService;

    public DeanService(ReportRepository reportRepository,
                       FeedbackSessionRepository sessionRepository,
                       FeedbackResponseRepository responseRepository,
                       QuestionRepository questionRepository,
                       AnalysisStrategy analysisStrategy,
                       PdfReportGenerator pdfReportGenerator,
                       NotificationService notificationService,
                       AuditService auditService) {
        this.reportRepository = reportRepository;
        this.sessionRepository = sessionRepository;
        this.responseRepository = responseRepository;
        this.questionRepository = questionRepository;
        this.analysisStrategy = analysisStrategy;
        this.pdfReportGenerator = pdfReportGenerator;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    /**
     * Lists reports that are awaiting Dean review (FR17).
     */
    public List<Report> getPendingReports() {
        return reportRepository.findByStatus(ReportStatus.PENDING_APPROVAL);
    }

    /**
     * Approves a report and automatically triggers emailing to the LIC (FR17, FR20).
     */
    @Transactional
    public Report approveReport(Long reportId, String deanName, String comment) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Report not found: " + reportId));

        report.setStatus(ReportStatus.APPROVED);
        report.setDeanName(deanName);
        report.setDeanComment(comment);
        report.setApprovalDate(LocalDate.now());

        // Re-generate the official PDF stamping the Dean's approval and comments
        FeedbackSession session = sessionRepository.findById(report.getSessionId()).orElse(null);
        if (session != null && report.getPdfFilePath() != null) {
            try {
                List<FeedbackResponse> responses = responseRepository.findBySessionId(session.getId());
                List<Question> questions = questionRepository.findByActiveOrderByOrderNumAsc(true);
                AnalysisResult analysis = analysisStrategy.analyze(session, questions, responses);
                try (FileOutputStream fos = new FileOutputStream(new File(report.getPdfFilePath()))) {
                    pdfReportGenerator.generateReport(report, analysis, fos);
                }
            } catch (Exception ignored) {
            }
        }

        report = reportRepository.save(report);

        auditService.logAction(deanName, "REPORT_APPROVED",
                "Dean approved report ID " + reportId + " with comment: " + comment);

        // Automatically dispatch approved PDF to Lecturer in Charge (FR20)
        notificationService.sendApprovedReportEmail(report);

        return report;
    }

    /**
     * Rejects a report with a comment and returns it to Administrator (FR17, FR18).
     */
    @Transactional
    public Report rejectReport(Long reportId, String deanName, String comment) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Report not found: " + reportId));

        report.setStatus(ReportStatus.REJECTED);
        report.setDeanName(deanName);
        report.setDeanComment(comment);
        report = reportRepository.save(report);

        auditService.logAction(deanName, "REPORT_REJECTED",
                "Dean rejected report ID " + reportId + " with comment: " + comment);
        return report;
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }
}
