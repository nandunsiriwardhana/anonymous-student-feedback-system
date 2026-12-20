package lk.sliit.feedback.controller;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import lk.sliit.feedback.exception.DuplicateSubmissionException;
import lk.sliit.feedback.exception.InvalidAccessCodeException;
import lk.sliit.feedback.exception.SessionClosedException;
import lk.sliit.feedback.model.FeedbackSession;
import lk.sliit.feedback.model.question.Question;
import lk.sliit.feedback.service.FeedbackService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;

/**
 * Controller handling anonymous student feedback (FR1-FR6).
 * Fully mobile responsive (tested at 360px) and enforces strict anonymity.
 */
@Controller
@RequestMapping("/feedback")
public class StudentFeedbackController {

    private final FeedbackService feedbackService;

    public StudentFeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    /**
     * Entry page where students enter single-use access code or land via QR code (FR2, FR9).
     */
    @GetMapping
    public String showCodeEntry(@RequestParam(value = "code", required = false) String code,
                                Model model) {
        if (code != null && !code.trim().isEmpty()) {
            return "redirect:/feedback/form?code=" + code.trim();
        }
        return "student/enter-code";
    }

    /**
     * Renders feedback questionnaire matching SLIIT Version 1.3 (FR3, FR4).
     */
    @GetMapping("/form")
    public String showFeedbackForm(@RequestParam("code") String code, Model model) {
        try {
            FeedbackSession session = feedbackService.validateAccessCode(code);
            List<Question> questions = feedbackService.getActiveQuestions();

            model.addAttribute("session", session);
            model.addAttribute("accessCode", code.trim());
            model.addAttribute("questions", questions);
            return "student/form";
        } catch (InvalidAccessCodeException | DuplicateSubmissionException | SessionClosedException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "student/enter-code";
        }
    }

    /**
     * Handles submission of anonymous answers (FR4, FR5, FR6).
     */
    @PostMapping("/submit")
    public String submitFeedback(@RequestParam("accessCode") String accessCode,
                                 @RequestParam Map<String, String> allParams,
                                 Model model) {
        try {
            // Validate mandatory questions
            List<Question> questions = feedbackService.getActiveQuestions();
            for (Question q : questions) {
                if (q.isMandatory()) {
                    String val = allParams.get("q_" + q.getId());
                    if (val == null || val.trim().isEmpty()) {
                        model.addAttribute("errorMessage", "Please answer the mandatory question: " + q.getQuestionText());
                        FeedbackSession session = feedbackService.validateAccessCode(accessCode);
                        model.addAttribute("session", session);
                        model.addAttribute("accessCode", accessCode.trim());
                        model.addAttribute("questions", questions);
                        return "student/form";
                    }
                }
            }

            feedbackService.submitFeedback(accessCode, allParams);
            return "redirect:/feedback/success";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "student/enter-code";
        }
    }

    /**
     * Confirmation page (FR6: Confirmation message, no personal information stored or shown).
     */
    @GetMapping("/success")
    public String showSuccessPage() {
        return "student/success";
    }

    /**
     * Dynamically generates QR code image for a session link (FR2, FR9).
     */
    @GetMapping(value = "/qr/{sessionId}", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public byte[] generateQrCode(@PathVariable("sessionId") Long sessionId,
                                 @RequestParam(value = "url", required = false) String url) throws Exception {
        String targetUrl = (url != null && !url.isEmpty())
                ? url
                : "http://localhost:8080/feedback";

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(targetUrl, BarcodeFormat.QR_CODE, 250, 250);

        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
        return pngOutputStream.toByteArray();
    }
}
