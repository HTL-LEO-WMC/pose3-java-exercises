package at.htlleonding.advanced;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.Comparator;
import java.util.function.LongSupplier;

/** Given in the starter code: reports a deadlock or a hang after a delay and ends the program. */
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

    /**
     * Ends the program when the progress counter has not moved for the given time. Catches the hangs that
     * start() cannot see: threads parked on a Semaphore or a Condition hold no monitor, so there is no "deadlock".
     */
    public static void exitWhenStuck(LongSupplier progress, long millis) {
        Thread detector = new Thread(() -> {
            long last = -1;
            while (true) {
                sleepQuietly(millis);
                long now = progress.getAsLong();
                if (now == last) {
                    System.out.println("STUCK: no progress for " + millis + " ms, stopped at " + now + ". Thread states:");
                    Thread.getAllStackTraces().keySet().stream()
                            .filter(t -> t.getName().startsWith("producer") || t.getName().startsWith("consumer"))
                            .sorted(Comparator.comparing(Thread::getName))
                            .forEach(t -> System.out.println("  " + t.getName() + " " + t.getState()));
                    System.exit(1);
                }
                last = now;
            }
        }, "stuck-detector");
        detector.setDaemon(true);
        detector.start();
    }

    public static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
