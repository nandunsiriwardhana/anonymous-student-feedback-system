package lk.sliit.feedback.service;

import lk.sliit.feedback.exception.InsufficientResponsesException;
import lk.sliit.feedback.model.*;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests verifying Admin Service, access code generation, and threshold enforcement (FR7, FR9, FR15).
 */
@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private FeedbackSessionRepository sessionRepository;

    @Mock
    private ModuleRepository moduleRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AccessCodeRepository accessCodeRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private FeedbackResponseRepository responseRepository;

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private AnalysisStrategy analysisStrategy;

    @Mock
    private PdfReportGenerator pdfReportGenerator;

    @Mock
    private AuditService auditService;

    @InjectMocks
    private AdminService adminService;

    private FeedbackSession session;

    @BeforeEach
    void setUp() {
        Module module = new Module("EC1022", "Electrical Systems", 3, "EEE");
        LecturerInCharge lic = new LecturerInCharge("lic", "hash", "Prof. Test", "lic@sliit.lk", "EEE");
        session = new FeedbackSession(module, lic, "2026 Sem 1", LocalDate.now(), LocalDate.now().plusMonths(1), 50);
        session.setId(1L);
        session.setMinimumResponseThreshold(5);
    }

    @Test
    void testMinimumResponseThresholdRefusesReportGeneration() {
        when(sessionRepository.findById(1L)).thenReturn(Optional.of(session));
        // Simulate only 3 responses when threshold is 5 (FR15)
        when(responseRepository.countBySessionId(1L)).thenReturn(3L);

        InsufficientResponsesException ex = assertThrows(InsufficientResponsesException.class, () ->
                adminService.closeSessionAndGenerateReport(1L));

        assertEquals(3, ex.getActualCount());
        assertEquals(5, ex.getRequiredCount());
        verify(auditService).logAction(eq("ADMIN"), eq("REPORT_THRESHOLD_ALERT"), anyString());
    }

    @Test
    void testGenerateAccessCodesBatch() {
        when(sessionRepository.findById(1L)).thenReturn(Optional.of(session));

        var codes = adminService.generateAccessCodes(1L, 10);
        assertEquals(10, codes.size());
        verify(accessCodeRepository, times(10)).save(any(AccessCode.class));
    }
}
