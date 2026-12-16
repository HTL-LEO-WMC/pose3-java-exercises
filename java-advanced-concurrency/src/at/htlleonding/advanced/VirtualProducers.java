package at.htlleonding.advanced;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** Version 6: ten thousand producers, each blocking on a slow "network call", as virtual threads. */
public class VirtualProducers {

    private static final int PRODUCERS = 10_000;
    private static final int CONSUMERS = 8;

    public static void main(String[] args) throws InterruptedException {
        LinkedBlockingQueue<Integer> orders = new LinkedBlockingQueue<>(1_000);
        AtomicInteger processed = new AtomicInteger();
        long start = System.nanoTime();

        try (ExecutorService vt = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < PRODUCERS; i++) {
                int shop = i;
                vt.submit(() -> {
                    orders.put(fetchOrder(shop));          // blocks 200 ms on the "network", costs nothing
                    return null;
                });
            }
            for (int i = 0; i < CONSUMERS; i++) {
                vt.submit(() -> {
                    while (processed.get() < PRODUCERS) {
                        Integer order = orders.poll(100, TimeUnit.MILLISECONDS);
                        if (order != null) {
                            processed.incrementAndGet();
                        }
                    }
                    return null;
                });
            }
        }                                                  // close() waits for every task

        long millis = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%,d orders fetched by %,d virtual threads and processed by %d consumers in %,d ms%n",
                processed.get(), PRODUCERS, CONSUMERS, millis);
        System.out.printf("sequentially that would have taken %,d ms%n", PRODUCERS * 200L);
    }

    static int fetchOrder(int shop) throws InterruptedException {
        Thread.sleep(200);                                 // the network
        return shop;
    }
}
