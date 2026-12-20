package lk.sliit.feedback.service;

import lk.sliit.feedback.exception.ReportNotApprovedException;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests verifying Dean approval workflow and email dispatch constraints (FR16, FR17, FR20, FR21).
 */
@ExtendWith(MockitoExtension.class)
class DeanServiceTest {

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private FeedbackSessionRepository sessionRepository;

    @Mock
    private FeedbackResponseRepository responseRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private AnalysisStrategy analysisStrategy;

    @Mock
    private PdfReportGenerator pdfReportGenerator;

    @Mock
    private NotificationService notificationService;

    @Mock
    private AuditService auditService;

    @InjectMocks
    private DeanService deanService;

    private Report pendingReport;

    @BeforeEach
    void setUp() {
        pendingReport = new Report();
        pendingReport.setId(10L);
        pendingReport.setSessionId(1L);
        pendingReport.setStatus(ReportStatus.PENDING_APPROVAL);
        pendingReport.setLecturerEmail("chulantha.k@sliit.lk");
        pendingReport.setModuleCode("EC1022");
    }

    @Test
    void testApproveReportUpdatesStatusAndTriggersEmail() {
        when(reportRepository.findById(10L)).thenReturn(Optional.of(pendingReport));
        when(reportRepository.save(any(Report.class))).thenAnswer(i -> i.getArgument(0));

        Report approved = deanService.approveReport(10L, "Prof. Jagath Peiris", "Commendable performance.");

        assertEquals(ReportStatus.APPROVED, approved.getStatus());
        assertEquals("Prof. Jagath Peiris", approved.getDeanName());
        assertEquals("Commendable performance.", approved.getDeanComment());

        verify(notificationService).sendApprovedReportEmail(approved);
        verify(auditService).logAction(eq("Prof. Jagath Peiris"), eq("REPORT_APPROVED"), anyString());
    }

    @Test
    void testRejectReportUpdatesStatusToRejected() {
        when(reportRepository.findById(10L)).thenReturn(Optional.of(pendingReport));
        when(reportRepository.save(any(Report.class))).thenAnswer(i -> i.getArgument(0));

        Report rejected = deanService.rejectReport(10L, "Prof. Jagath Peiris", "Incomplete lab evaluations.");

        assertEquals(ReportStatus.REJECTED, rejected.getStatus());
        verifyNoInteractions(notificationService); // FR21: Never emailed when not approved
        verify(auditService).logAction(eq("Prof. Jagath Peiris"), eq("REPORT_REJECTED"), anyString());
    }
}
