package at.htlleonding.advanced;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Given in the starter code: runs producers and consumers against any Buffer implementation and
 * checks that every item arrived exactly once. Usage: ProducerConsumerDemo <buffer> [producers consumers itemsPerProducer]
 * where <buffer> is monitor, semaphore, brokensemaphore, polling, condition or queue.
 */
public class ProducerConsumerDemo {

    private static final int CAPACITY = 5;

    public static void main(String[] args) throws InterruptedException {
        String kind = args.length > 0 ? args[0] : "monitor";
        int producers = args.length > 1 ? Integer.parseInt(args[1]) : 2;
        int consumers = args.length > 2 ? Integer.parseInt(args[2]) : 3;
        int itemsPerProducer = args.length > 3 ? Integer.parseInt(args[3]) : 100_000;

        Buffer<Integer> buffer = create(kind);
        int totalItems = producers * itemsPerProducer;
        AtomicLong sum = new AtomicLong();
        AtomicLong count = new AtomicLong();

        Watchdog.start(3000);                                  // reports a monitor deadlock
        Watchdog.exitAfter(60_000, "gave up after 60 seconds: something hangs without a deadlock");

        long start = System.nanoTime();
        Thread[] threads = new Thread[producers + consumers];
        for (int p = 0; p < producers; p++) {
            int base = p * itemsPerProducer;
            threads[p] = new Thread(() -> {
                try {
                    for (int i = 0; i < itemsPerProducer; i++) {
                        buffer.put(base + i);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "producer-" + p);
        }
        for (int c = 0; c < consumers; c++) {
            threads[producers + c] = new Thread(() -> {
                try {
                    while (count.get() < totalItems) {
                        Integer item = buffer.take();
                        sum.addAndGet(item);
                        count.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "consumer-" + c);
        }
        for (Thread t : threads) {
            t.start();
        }
        for (int p = 0; p < producers; p++) {
            threads[p].join();                                 // producers finish on their own
        }
        while (count.get() < totalItems) {                     // consumers drain the rest
            Thread.sleep(10);
        }
        for (int c = 0; c < consumers; c++) {
            threads[producers + c].interrupt();                // a consumer may be parked in take()
            threads[producers + c].join();
        }
        long millis = (System.nanoTime() - start) / 1_000_000;

        long expectedSum = (long) totalItems * (totalItems - 1) / 2;
        System.out.printf("%-10s %d producers, %d consumers, %,d items in %,d ms%n", kind, producers, consumers, totalItems, millis);
        System.out.printf("           count %,d (expected %,d), sum %s, buffer left %d%n",
                count.get(), totalItems, sum.get() == expectedSum ? "correct" : "WRONG " + sum.get(), buffer.size());
    }

    static Buffer<Integer> create(String kind) {
        return switch (kind) {
            case "monitor" -> new MonitorBuffer<>(CAPACITY);
            case "semaphore" -> new SemaphoreBuffer<>(CAPACITY);
            case "brokensemaphore" -> new BrokenSemaphoreBuffer<>(CAPACITY);
            case "polling" -> new PollingBuffer<>(CAPACITY);
            case "condition" -> new ConditionBuffer<>(CAPACITY);
            case "queue" -> new QueueBuffer<>(CAPACITY);
            default -> throw new IllegalArgumentException("unknown buffer: " + kind);
        };
    }
}
