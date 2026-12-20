package lk.sliit.feedback.controller;

import jakarta.servlet.http.HttpSession;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.model.User;
import lk.sliit.feedback.repository.ReportRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Lecturer in Charge (LIC) Portal Controller (FR23).
 * Read-only view for lecturers to see approved evaluation reports for their modules.
 */
@Controller
@RequestMapping("/lic")
public class LicController {

    private final ReportRepository reportRepository;

    public LicController(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("currentUser");
        String role = (String) session.getAttribute("userRole");

        if (user == null || !"LIC".equals(role)) {
            return "redirect:/login";
        }

        List<Report> reports = reportRepository.findByLecturerEmail(user.getEmail()).stream()
                .filter(r -> r.getStatus() == ReportStatus.APPROVED)
                .collect(Collectors.toList());

        model.addAttribute("reports", reports);
        model.addAttribute("lecturerName", user.getFullName());
        return "lic/dashboard";
    }
}
