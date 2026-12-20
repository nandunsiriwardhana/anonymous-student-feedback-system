package lk.sliit.feedback.exception;

/**
 * Thrown when a submitted access code does not exist or is malformed.
 */
public class InvalidAccessCodeException extends RuntimeException {
    public InvalidAccessCodeException(String message) {
        super(message);
    }
}
