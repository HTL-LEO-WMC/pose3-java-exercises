package at.htlleonding.advanced;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

/** Given in the starter code: reports a deadlock after a delay and ends the program. */
public final class Watchdog {

    private Watchdog() { }

    public static void start(long delayMillis) {
        Thread watchdog = new Thread(() -> {
            sleepQuietly(delayMillis);
            ThreadMXBean threads = ManagementFactory.getThreadMXBean();
            long[] ids = threads.findDeadlockedThreads();
            if (ids == null) {
                return;
            }
            System.out.println("DEADLOCK between " + ids.length + " threads:");
            for (ThreadInfo info : threads.getThreadInfo(ids)) {
                System.out.println("  " + info.getThreadName() + " waits for " + info.getLockName()
                        + " held by " + info.getLockOwnerName());
            }
            System.exit(1);
        }, "watchdog");
        watchdog.setDaemon(true);
        watchdog.start();
    }

    /** Ends the program after the delay whatever happens, for demos that hang without a monitor deadlock. */
    public static void exitAfter(long delayMillis, String message) {
        Thread killer = new Thread(() -> {
            sleepQuietly(delayMillis);
            System.out.println(message);
            System.exit(1);
        }, "exit-after");
        killer.setDaemon(true);
        killer.start();
    }

    public static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
