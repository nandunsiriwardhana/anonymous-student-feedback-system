package lk.sliit.feedback.exception;

/**
 * Thrown when automatic email delivery of an approved report to the LIC fails.
 */
public class EmailDeliveryException extends RuntimeException {
    public EmailDeliveryException(String message, Throwable cause) {
        super(message, cause);
    }
}
