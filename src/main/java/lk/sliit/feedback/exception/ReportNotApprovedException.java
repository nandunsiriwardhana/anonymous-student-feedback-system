package lk.sliit.feedback.exception;

/**
 * Thrown when an email dispatch is attempted on a report that has not yet been approved by the Dean (FR21).
 */
public class ReportNotApprovedException extends RuntimeException {
    public ReportNotApprovedException(String message) {
        super(message);
    }
}
