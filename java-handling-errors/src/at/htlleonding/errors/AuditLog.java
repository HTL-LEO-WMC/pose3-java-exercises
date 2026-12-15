package at.htlleonding.errors;

// Step 7: a resource of our own. close() may fail, and the caller must still see the original problem
public class AuditLog implements AutoCloseable {

    private final String mName;
    private final boolean mFailOnClose;

    public AuditLog(String name, boolean failOnClose) {
        mName = name;
        mFailOnClose = failOnClose;
        System.out.println("audit " + mName + " opened");
    }

    public void note(String message) {
        System.out.println("audit " + mName + ": " + message);
    }

    @Override
    public void close() {
        System.out.println("audit " + mName + " closing");
        if (mFailOnClose) {
            throw new IllegalStateException("flush of " + mName + " failed");
        }
    }
}
