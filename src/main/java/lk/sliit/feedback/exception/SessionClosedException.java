package lk.sliit.feedback.exception;

/**
 * Thrown when attempting to submit feedback to a closed or expired session.
 */
public class SessionClosedException extends RuntimeException {
    public SessionClosedException(String message) {
        super(message);
    }
}
