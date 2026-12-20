package lk.sliit.feedback.exception;

/**
 * Thrown when report generation is attempted but total responses are below the minimum threshold (FR15).
 */
public class InsufficientResponsesException extends RuntimeException {
    private final int actualCount;
    private final int requiredCount;

    public InsufficientResponsesException(int actualCount, int requiredCount) {
        super("Cannot generate report: Anonymous threshold requires at least " + requiredCount +
              " responses, but only " + actualCount + " received.");
        this.actualCount = actualCount;
        this.requiredCount = requiredCount;
    }

    public int getActualCount() {
        return actualCount;
    }

    public int getRequiredCount() {
        return requiredCount;
    }
}
