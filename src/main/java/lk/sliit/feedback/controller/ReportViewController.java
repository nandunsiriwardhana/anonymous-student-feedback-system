package lk.sliit.feedback.controller;

import jakarta.servlet.http.HttpServletResponse;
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
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.File;
import java.util.List;

/**
 * Controller for downloading and previewing generated reports (FR14).
 */
@Controller
@RequestMapping("/reports")
public class ReportViewController {

    private final ReportRepository reportRepository;
    private final FeedbackSessionRepository sessionRepository;
    private final FeedbackResponseRepository responseRepository;
    private final QuestionRepository questionRepository;
    private final AnalysisStrategy analysisStrategy;

    public ReportViewController(ReportRepository reportRepository,
                                FeedbackSessionRepository sessionRepository,
                                FeedbackResponseRepository responseRepository,
                                QuestionRepository questionRepository,
                                AnalysisStrategy analysisStrategy) {
        this.reportRepository = reportRepository;
        this.sessionRepository = sessionRepository;
        this.responseRepository = responseRepository;
        this.questionRepository = questionRepository;
        this.analysisStrategy = analysisStrategy;
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<FileSystemResource> downloadPdf(@PathVariable("id") Long id, HttpServletResponse response) {
        Report report = reportRepository.findById(id).orElseThrow();
        if (report.getPdfFilePath() == null) {
            return ResponseEntity.notFound().build();
        }

        File file = new File(report.getPdfFilePath());
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(new FileSystemResource(file));
    }

    @GetMapping("/{id}/preview")
    public String previewReport(@PathVariable("id") Long id, Model model) {
        Report report = reportRepository.findById(id).orElseThrow();
        FeedbackSession session = sessionRepository.findById(report.getSessionId()).orElseThrow();
        List<FeedbackResponse> responses = responseRepository.findBySessionId(session.getId());
        List<Question> questions = questionRepository.findByActiveOrderByOrderNumAsc(true);

        AnalysisResult analysis = analysisStrategy.analyze(session, questions, responses);

        model.addAttribute("report", report);
        model.addAttribute("analysis", analysis);
        return "report/view-report";
    }
}
