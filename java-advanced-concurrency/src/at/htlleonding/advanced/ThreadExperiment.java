package at.htlleonding.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadFactory;

/** Step: N platform threads versus N virtual threads, each sleeping one second. Usage: ThreadExperiment [N] */
public class ThreadExperiment {

    public static void main(String[] args) throws InterruptedException {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 20_000;

        System.out.printf("%,d platform threads ... ", n);
        System.out.println(run(n, Thread.ofPlatform().factory()));

        System.out.printf("%,d virtual threads ...  ", n);
        System.out.println(run(n, Thread.ofVirtual().factory()));
    }

    static String run(int n, ThreadFactory factory) throws InterruptedException {
        long start = System.nanoTime();
        List<Thread> threads = new ArrayList<>(n);
        try {
            for (int i = 0; i < n; i++) {
                Thread t = factory.newThread(() -> Watchdog.sleepQuietly(1000));
                t.start();
                threads.add(t);
            }
        } catch (OutOfMemoryError e) {
            return "OutOfMemoryError after " + threads.size() + " threads: " + e.getMessage();
        }
        for (Thread t : threads) {
            t.join();
        }
        return String.format("%,d ms", (System.nanoTime() - start) / 1_000_000);
    }
}
