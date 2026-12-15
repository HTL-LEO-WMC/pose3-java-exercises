package at.htlleonding.errors;

import java.io.IOException;

// Step 7: what happens when the body AND close() throw
public class Suppressed {

    public static void main(String[] args) {
        try (AuditLog audit = new AuditLog("demo", true)) {
            audit.note("about to fail");
            throw new IOException("body failed");
        } catch (IOException e) {
            System.out.println("caught: " + e.getMessage());
            for (Throwable s : e.getSuppressed()) {
                System.out.println("suppressed: " + s.getMessage());
            }
        }
    }
}
