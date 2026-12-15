package at.htlleonding.advanced;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

/** Step: the broken counter fixed without a lock, and LongAdder under contention. */
public class AtomicsDemo {

    private static final int THREADS = 8;
    private static final int INCREMENTS = 1_000_000;

    static int sPlain = 0;
    static final AtomicInteger sAtomic = new AtomicInteger();
    static final LongAdder sAdder = new LongAdder();

    public static void main(String[] args) throws InterruptedException {
        long t1 = time(() -> sPlain++);
        long t2 = time(sAtomic::incrementAndGet);
        long t3 = time(sAdder::increment);
        int expected = THREADS * INCREMENTS;
        System.out.printf("plain int:     %,d of %,d in %,d ms%n", sPlain, expected, t1);
        System.out.printf("AtomicInteger: %,d of %,d in %,d ms%n", sAtomic.get(), expected, t2);
        System.out.printf("LongAdder:     %,d of %,d in %,d ms%n", sAdder.sum(), expected, t3);

        AtomicInteger a = new AtomicInteger(5);
        System.out.println("compareAndSet(5, 6): " + a.compareAndSet(5, 6) + ", value " + a.get());
        System.out.println("compareAndSet(5, 7): " + a.compareAndSet(5, 7) + ", value " + a.get());
        System.out.println("getAndUpdate(x -> x * 2): " + a.getAndUpdate(x -> x * 2) + ", value " + a.get());
    }

    static long time(Runnable increment) throws InterruptedException {
        long start = System.nanoTime();
        Thread[] threads = new Thread[THREADS];
        for (int t = 0; t < THREADS; t++) {
            threads[t] = new Thread(() -> {
                for (int i = 0; i < INCREMENTS; i++) increment.run();
            });
            threads[t].start();
        }
        for (Thread t : threads) t.join();
        return (System.nanoTime() - start) / 1_000_000;
    }
}
