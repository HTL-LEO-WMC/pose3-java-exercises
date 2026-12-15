package at.htlleonding.advanced;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/** Step: Semaphore, CountDownLatch and CyclicBarrier, each in ten lines. */
public class SynchronisersDemo {

    public static void main(String[] args) throws InterruptedException {
        semaphore();
        latch();
        barrier();
    }

    static void semaphore() throws InterruptedException {
        Semaphore permits = new Semaphore(3);                  // at most 3 "connections" at once
        AtomicInteger inside = new AtomicInteger();
        AtomicInteger maxInside = new AtomicInteger();
        Thread[] workers = new Thread[10];
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                try {
                    permits.acquire();
                    try {
                        int now = inside.incrementAndGet();
                        maxInside.accumulateAndGet(now, Math::max);
                        Thread.sleep(50);                       // the query
                        inside.decrementAndGet();
                    } finally {
                        permits.release();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            workers[i].start();
        }
        for (Thread w : workers) w.join();
        System.out.println("semaphore: 10 workers, never more than " + maxInside.get() + " inside at once");
    }

    static void latch() throws InterruptedException {
        CountDownLatch ready = new CountDownLatch(3);
        for (int i = 0; i < 3; i++) {
            int id = i;
            new Thread(() -> {
                Watchdog.sleepQuietly(100 * (id + 1));         // warm-up of different length
                System.out.println("latch: worker " + id + " ready");
                ready.countDown();
            }).start();
        }
        ready.await();                                          // main continues when all three counted down
        System.out.println("latch: all three ready, main continues");
    }

    static void barrier() throws InterruptedException {
        CyclicBarrier round = new CyclicBarrier(4, () -> System.out.println("barrier: round done"));
        Thread[] workers = new Thread[4];
        for (int i = 0; i < 4; i++) {
            int id = i;
            workers[i] = new Thread(() -> {
                try {
                    for (int r = 1; r <= 3; r++) {
                        Watchdog.sleepQuietly(20 * (id + 1));   // uneven work per round
                        round.await();                          // everybody finishes round r before r + 1 starts
                    }
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
            workers[i].start();
        }
        for (Thread w : workers) w.join();
        System.out.println("barrier: 4 workers, 3 rounds, in step");
    }
}
