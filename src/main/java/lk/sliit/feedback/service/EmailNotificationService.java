package lk.sliit.feedback.service;

import jakarta.mail.internet.MimeMessage;
import lk.sliit.feedback.exception.EmailDeliveryException;
import lk.sliit.feedback.exception.ReportNotApprovedException;
import lk.sliit.feedback.model.EmailDeliveryLog;
import lk.sliit.feedback.model.EmailStatus;
import lk.sliit.feedback.model.Report;
import lk.sliit.feedback.model.ReportStatus;
import lk.sliit.feedback.repository.EmailDeliveryLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;

/**
 * Robust Email Notification Service with retry handling and delivery tracking (FR20, FR21, FR22).
 */
@Service
public class EmailNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    private final JavaMailSender mailSender;
    private final EmailDeliveryLogRepository emailLogRepository;
    private final AuditService auditService;

    @Value("${feedback.mail.enabled:false}")
    private boolean mailEnabled;

    @Value("${feedback.mail.max-retries:3}")
    private int maxRetries;

    @Value("${feedback.mail.sender-address:feedback-noreply@eng.sliit.lk}")
    private String senderAddress;

    public EmailNotificationService(JavaMailSender mailSender,
                                  EmailDeliveryLogRepository emailLogRepository,
                                  AuditService auditService) {
        this.mailSender = mailSender;
        this.emailLogRepository = emailLogRepository;
        this.auditService = auditService;
    }

    @Override
    @Async
    public void sendApprovedReportEmail(Report report) {
        // Enforce FR21: A report must NEVER be emailed before approval
        if (report.getStatus() != ReportStatus.APPROVED) {
            throw new ReportNotApprovedException("Cannot email report ID " + report.getId() +
                    " because its status is " + report.getStatus() + ". Only APPROVED reports can be dispatched.");
        }

        EmailDeliveryLog deliveryLog = new EmailDeliveryLog(
                report.getId(),
                report.getLecturerEmail(),
                EmailStatus.PENDING,
                null
        );
        deliveryLog = emailLogRepository.save(deliveryLog);

        int attempts = 0;
        boolean sentSuccessfully = false;
        String lastError = null;

        while (attempts < maxRetries && !sentSuccessfully) {
            attempts++;
            deliveryLog.setRetryCount(attempts);
            deliveryLog.setLastAttempt(LocalDateTime.now());

            try {
                if (mailEnabled) {
                    MimeMessage message = mailSender.createMimeMessage();
                    MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

                    helper.setFrom(senderAddress);
                    helper.setTo(report.getLecturerEmail());
                    helper.setSubject("Approved Student Feedback Evaluation Report - " + report.getModuleCode() + " (" + report.getSemester() + ")");

                    String htmlBody = "<html><body>" +
                            "<h3>Dear " + report.getLecturerName() + ",</h3>" +
                            "<p>The Dean of Faculty has reviewed and approved the student feedback evaluation report for your module:</p>" +
                            "<ul>" +
                            "<li><strong>Module:</strong> " + report.getModuleCode() + " - " + report.getModuleName() + "</li>" +
                            "<li><strong>Semester:</strong> " + report.getSemester() + "</li>" +
                            "<li><strong>Overall Score:</strong> " + report.getOverallScore() + " / 5.0</li>" +
                            "<li><strong>Total Student Responses:</strong> " + report.getTotalResponses() + " (" + report.getResponseRate() + "%)</li>" +
                            "<li><strong>Dean's Remarks:</strong> " + (report.getDeanComment() != null ? report.getDeanComment() : "Approved without remarks") + "</li>" +
                            "</ul>" +
                            "<p>Please find the official approved evaluation report attached as a PDF.</p>" +
                            "<p>Best regards,<br/>Faculty Quality Assurance Committee<br/>SLIIT Faculty of Engineering</p>" +
                            "</body></html>";

                    helper.setText(htmlBody, true);

                    if (report.getPdfFilePath() != null) {
                        File file = new File(report.getPdfFilePath());
                        if (file.exists()) {
                            helper.addAttachment(file.getName(), new FileSystemResource(file));
                        }
                    }

                    mailSender.send(message);
                } else {
                    // Sandbox/Local simulation mode: logs email dispatch cleanly without failing
                    log.info("[SANDBOX EMAIL] Successfully simulated sending report {} to {}",
                            report.getId(), report.getLecturerEmail());
                }

                sentSuccessfully = true;
                deliveryLog.setStatus(EmailStatus.SENT);
                deliveryLog.setErrorMessage("Delivered successfully to " + report.getLecturerEmail());
                emailLogRepository.save(deliveryLog);

                auditService.logAction("SYSTEM", "EMAIL_DELIVERY_SUCCESS",
                        "Report " + report.getId() + " emailed to " + report.getLecturerEmail() + " on attempt " + attempts);
                log.info("Report {} successfully sent to {}", report.getId(), report.getLecturerEmail());

            } catch (Exception ex) {
                lastError = ex.getMessage();
                log.warn("Attempt {} to email report {} failed: {}", attempts, report.getId(), ex.getMessage());
                if (attempts < maxRetries) {
                    deliveryLog.setStatus(EmailStatus.RETRYING);
                    deliveryLog.setErrorMessage("Retry " + attempts + "/" + maxRetries + ": " + ex.getMessage());
                    emailLogRepository.save(deliveryLog);
                    try {
                        Thread.sleep(1000); // brief backoff before retry
                    } catch (InterruptedException ignored) {
                    }
                }
            }
        }

        if (!sentSuccessfully) {
            deliveryLog.setStatus(EmailStatus.FAILED);
            deliveryLog.setErrorMessage("Exceeded max retries (" + maxRetries + "). Error: " + lastError);
            emailLogRepository.save(deliveryLog);

            auditService.logAction("SYSTEM", "EMAIL_DELIVERY_FAILED",
                    "Failed to deliver report " + report.getId() + " to " + report.getLecturerEmail() + " after " + maxRetries + " attempts");
            throw new EmailDeliveryException("Failed to deliver report to " + report.getLecturerEmail() +
                    " after " + maxRetries + " attempts", new RuntimeException(lastError));
        }
    }
}
