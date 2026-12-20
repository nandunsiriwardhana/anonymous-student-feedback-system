package lk.sliit.feedback.exception;

/**
 * Thrown when a student attempts to submit feedback using an access code that has already been used.
 */
public class DuplicateSubmissionException extends RuntimeException {
    public DuplicateSubmissionException(String message) {
        super(message);
    }
}
