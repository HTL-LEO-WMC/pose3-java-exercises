package at.htlleonding.threads;

/** Step 10: a greedy thread re-takes the monitor immediately; the others rarely get in. */
public class Starvation {

    private static final Object LOCK = new Object();
    private static volatile boolean sRunning = true;

    public static void main(String[] args) throws InterruptedException {
        int[] turns = new int[3];
        Thread[] workers = new Thread[3];
        for (int i = 0; i < 3; i++) {
            int me = i;
            workers[i] = new Thread(() -> {
                while (sRunning) {
                    synchronized (LOCK) {
                        turns[me]++;
                        if (me == 0) {
                            busyWork(200_000);          // the greedy one holds the lock long ...
                        }
                    }
                    // ... and asks for it again immediately, before the others wake up
                }
            }, "worker-" + i);
            workers[i].start();
        }

        Thread.sleep(2000);
        sRunning = false;
        for (Thread w : workers) {
            w.join();
        }
        for (int i = 0; i < 3; i++) {
            System.out.printf("worker-%d got the lock %,d times%n", i, turns[i]);
        }
        System.out.println("starvation: the lock is not fair, the greedy thread wins almost every time");
    }

    static void busyWork(int iterations) {
        long x = 0;
        for (int i = 0; i < iterations; i++) {
            x += i % 7;
        }
        if (x == 42) System.out.println();          // keeps the JIT from removing the loop
    }
}
