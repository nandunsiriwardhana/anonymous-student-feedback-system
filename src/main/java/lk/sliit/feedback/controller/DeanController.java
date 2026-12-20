package lk.sliit.feedback.controller;

import jakarta.servlet.http.HttpSession;
import lk.sliit.feedback.dto.AnalysisResult;
import lk.sliit.feedback.model.FeedbackResponse;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.repository.FeedbackResponseRepository;
import lk.sliit.feedback.repository.FeedbackSessionRepository;
import lk.sliit.feedback.repository.QuestionRepository;
import lk.sliit.feedback.repository.ReportRepository;
import lk.sliit.feedback.service.AnalysisStrategy;
import lk.sliit.feedback.service.DeanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Dean Review & Approval Controller (FR16, FR17, FR18, FR20).
 * Features list view with approval checkboxes, individual review, and approval/rejection with comments.
 */
@Controller
@RequestMapping("/dean")
public class DeanController {

    private final DeanService deanService;
    private final ReportRepository reportRepository;
    private final FeedbackSessionRepository sessionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final QuestionRepository questionRepository;
    private final AnalysisStrategy analysisStrategy;

    public DeanController(DeanService deanService,
                          ReportRepository reportRepository,
                          FeedbackSessionRepository sessionRepository,
                          FeedbackResponseRepository responseRepository,
                          QuestionRepository questionRepository,
                          AnalysisStrategy analysisStrategy) {
        this.deanService = deanService;
        this.reportRepository = reportRepository;
        this.sessionRepository = sessionRepository;
        this.responseRepository = responseRepository;
        this.questionRepository = questionRepository;
        this.analysisStrategy = analysisStrategy;
    }

    private boolean checkDean(HttpSession session) {
        String role = (String) session.getAttribute("userRole");
        return "DEAN".equals(role);
    }

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!checkDean(session)) return "redirect:/login";

        List<Report> allReports = deanService.getAllReports();
        model.addAttribute("reports", allReports);
        return "dean/dashboard";
    }

    @GetMapping("/reports/{id}/review")
    public String reviewReport(@PathVariable("id") Long id, HttpSession session, Model model) {
        if (!checkDean(session)) return "redirect:/login";

        Report report = reportRepository.findById(id).orElseThrow();
        FeedbackSession feedbackSession = sessionRepository.findById(report.getSessionId()).orElseThrow();
        List<FeedbackResponse> responses = responseRepository.findBySessionId(feedbackSession.getId());
        List<Question> questions = questionRepository.findByActiveOrderByOrderNumAsc(true);

        AnalysisResult analysis = analysisStrategy.analyze(feedbackSession, questions, responses);

        model.addAttribute("report", report);
        model.addAttribute("analysis", analysis);
        return "dean/report-review";
    }

    @PostMapping("/reports/{id}/approve")
    public String approveReport(@PathVariable("id") Long id,
                                @RequestParam(value = "comment", defaultValue = "Approved") String comment,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        if (!checkDean(session)) return "redirect:/login";

        String deanName = (String) session.getAttribute("userFullName");
        try {
            deanService.approveReport(id, deanName, comment);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Report #" + id + " has been APPROVED! Automatic email dispatched to LIC.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error approving report: " + e.getMessage());
        }
        return "redirect:/dean";
    }

    @PostMapping("/reports/{id}/reject")
    public String rejectReport(@PathVariable("id") Long id,
                               @RequestParam("comment") String comment,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        if (!checkDean(session)) return "redirect:/login";

        String deanName = (String) session.getAttribute("userFullName");
        try {
            deanService.rejectReport(id, deanName, comment);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Report #" + id + " was REJECTED and returned to Administrator with remarks.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
        }
        return "redirect:/dean";
    }

    @PostMapping("/batch-approve")
    public String batchApprove(@RequestParam(value = "reportIds", required = false) List<Long> reportIds,
                               @RequestParam(value = "commonComment", defaultValue = "Approved in batch") String comment,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        if (!checkDean(session)) return "redirect:/login";

        if (reportIds == null || reportIds.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "No reports were selected for approval.");
            return "redirect:/dean";
        }

        String deanName = (String) session.getAttribute("userFullName");
        int count = 0;
        for (Long id : reportIds) {
            try {
                deanService.approveReport(id, deanName, comment);
                count++;
            } catch (Exception ignored) {
            }
        }

        redirectAttributes.addFlashAttribute("successMessage",
                "Successfully approved " + count + " report(s). Emails dispatched to respective LICs.");
        return "redirect:/dean";
    }
}
