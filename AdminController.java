package lk.sliit.feedback.controller;

import jakarta.servlet.http.HttpSession;
import lk.sliit.feedback.exception.InsufficientResponsesException;
import lk.sliit.feedback.model.AccessCode;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.Module;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.User;
import lk.sliit.feedback.repository.EmailDeliveryLogRepository;
import lk.sliit.feedback.repository.FeedbackResponseRepository;
import lk.sliit.feedback.repository.FeedbackSessionRepository;
import lk.sliit.feedback.service.AdminService;
import lk.sliit.feedback.service.AuditService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Administrator Controller (FR7, FR8, FR9, FR10, FR15, FR19, FR22).
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final FeedbackSessionRepository sessionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final EmailDeliveryLogRepository emailLogRepository;
    private final AuditService auditService;

    public AdminController(AdminService adminService,
                           FeedbackSessionRepository sessionRepository,
                           FeedbackResponseRepository responseRepository,
                           EmailDeliveryLogRepository emailLogRepository,
                           AuditService auditService) {
        this.adminService = adminService;
        this.sessionRepository = sessionRepository;
        this.responseRepository = responseRepository;
        this.emailLogRepository = emailLogRepository;
        this.auditService = auditService;
    }

    private boolean checkAdmin(HttpSession session) {
        String role = (String) session.getAttribute("userRole");
        return "ADMIN".equals(role);
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!checkAdmin(session)) {
            return "redirect:/login";
        }
        List<FeedbackSession> sessions = adminService.getAllSessions();
        model.addAttribute("sessions", sessions);
        model.addAttribute("modules", adminService.getAllModules());
        model.addAttribute("users", adminService.getAllUsers());
        return "admin/dashboard";
    }

    @PostMapping("/sessions/create")
    public String createSession(@RequestParam("moduleId") Long moduleId,
                                @RequestParam("lecturerId") Long lecturerId,
                                @RequestParam("semester") String semester,
                                @RequestParam("enrolledStudents") int enrolledStudents,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        if (!checkAdmin(session)) return "redirect:/login";
        try {
            adminService.createSession(moduleId, lecturerId, semester, enrolledStudents);
            redirectAttributes.addFlashAttribute("successMessage", "Feedback session created successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    @GetMapping("/sessions/{id}")
    public String sessionDetails(@PathVariable("id") Long id, HttpSession session, Model model) {
        if (!checkAdmin(session)) return "redirect:/login";
        FeedbackSession feedbackSession = sessionRepository.findById(id).orElseThrow();
        List<AccessCode> codes = adminService.getAccessCodesForSession(id);
        long responseCount = responseRepository.countBySessionId(id);

        model.addAttribute("session", feedbackSession);
        model.addAttribute("codes", codes);
        model.addAttribute("responseCount", responseCount);
        return "admin/session-detail";
    }

    @PostMapping("/sessions/{id}/generate-codes")
    public String generateCodes(@PathVariable("id") Long id,
                                @RequestParam("count") int count,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        if (!checkAdmin(session)) return "redirect:/login";
        try {
            adminService.generateAccessCodes(id, count);
            redirectAttributes.addFlashAttribute("successMessage", "Generated " + count + " new single-use access codes.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error generating codes: " + e.getMessage());
        }
        return "redirect:/admin/sessions/" + id;
    }

    @PostMapping("/sessions/{id}/close")
    public String closeSession(@PathVariable("id") Long id,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        if (!checkAdmin(session)) return "redirect:/login";
        try {
            Report report = adminService.closeSessionAndGenerateReport(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Session successfully closed! Report #" + report.getId() + " generated and sent for Dean Approval.");
        } catch (InsufficientResponsesException ire) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Cannot generate report (FR15): Received " + ire.getActualCount() +
                    " responses, which is below the minimum threshold of " + ire.getRequiredCount() + ".");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error closing session: " + e.getMessage());
        }
        return "redirect:/admin/sessions/" + id;
    }

    @GetMapping("/audit-log")
    public String viewAuditLog(HttpSession session, Model model) {
        if (!checkAdmin(session)) return "redirect:/login";
        model.addAttribute("logs", auditService.getAllLogs());
        return "admin/audit-log";
    }

    @GetMapping("/email-logs")
    public String viewEmailLogs(HttpSession session, Model model) {
        if (!checkAdmin(session)) return "redirect:/login";
        model.addAttribute("emailLogs", emailLogRepository.findAll());
        return "admin/email-logs";
    }
}
