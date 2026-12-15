package at.htlleonding.errors;

// Step 5: a checked exception in the loader's own vocabulary
public class InvalidRecordException extends Exception {

    private final int mLineNumber;

    public InvalidRecordException(String message, int lineNumber) {
        super(message);
        mLineNumber = lineNumber;
    }

    public InvalidRecordException(String message, int lineNumber, Throwable cause) {
        super(message, cause);
        mLineNumber = lineNumber;
    }

    public int getLineNumber() {
        return mLineNumber;
    }
}
