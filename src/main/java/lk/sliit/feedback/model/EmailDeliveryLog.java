package lk.sliit.feedback.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Email Delivery Log Entity (FR22).
 * Tracks the delivery status, retries, and errors of emailing approved reports to LICs.
 */
@Entity
@Table(name = "email_delivery_logs")
public class EmailDeliveryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long reportId;

    @Column(nullable = false)
    private String recipientEmail;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmailStatus status = EmailStatus.PENDING;

    private int retryCount = 0;

    private LocalDateTime lastAttempt;

    @Column(length = 2000)
    private String errorMessage;

    public EmailDeliveryLog() {
        this.lastAttempt = LocalDateTime.now();
    }

    public EmailDeliveryLog(Long reportId, String recipientEmail, EmailStatus status, String errorMessage) {
        this.reportId = reportId;
        this.recipientEmail = recipientEmail;
        this.status = status;
        this.errorMessage = errorMessage;
        this.lastAttempt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public String getRecipientEmail() {
        return recipientEmail;
    }

    public void setRecipientEmail(String recipientEmail) {
        this.recipientEmail = recipientEmail;
    }

    public EmailStatus getStatus() {
        return status;
    }

    public void setStatus(EmailStatus status) {
        this.status = status;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public LocalDateTime getLastAttempt() {
        return lastAttempt;
    }

    public void setLastAttempt(LocalDateTime lastAttempt) {
        this.lastAttempt = lastAttempt;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
