package at.htlleonding.threads;

/** Step 7: one variable, one value per thread. */
public class RequestContext {

    private static final ThreadLocal<String> sUser = ThreadLocal.withInitial(() -> "anonymous");

    static void handle(String user) {
        sUser.set(user);                                   // this thread's copy
        try {
            service();                                     // deep down, no parameter needed
        } finally {
            sUser.remove();                                // always, or a pooled thread leaks it
        }
    }

    static void service() {
        System.out.println(Thread.currentThread().getName() + " serves " + sUser.get());
    }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Thread(() -> handle("ada"), "req-1");
        Thread b = new Thread(() -> handle("grace"), "req-2");
        a.start();
        b.start();
        a.join();
        b.join();
        service();                                         // main never set it: anonymous
    }
}
