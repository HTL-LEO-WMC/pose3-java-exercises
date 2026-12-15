package at.htlleonding.threads;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

/**
 * Given in the starter code: a daemon thread that reports a deadlock after a delay,
 * waits for Enter so that you can take a thread dump, and then ends the program.
 */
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
                System.out.println("  " + info.getThreadName() + " waits for lock " + info.getLockName()
                        + " held by " + info.getLockOwnerName());
            }
            System.out.println("take a thread dump now: jcmd " + ProcessHandle.current().pid()
                    + " Thread.print, then press Enter here");
            try {
                System.in.read();
            } catch (java.io.IOException e) {
                // nothing to do, we exit anyway
            }
            System.exit(1);
        }, "watchdog");
        watchdog.setDaemon(true);
        watchdog.start();
    }

    public static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
