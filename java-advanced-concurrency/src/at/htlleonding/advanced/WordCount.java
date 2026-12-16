package at.htlleonding.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/** Step: ConcurrentHashMap. Thread-safe methods, and a two-line sequence that is still a race. */
public class WordCount {

    private static final String[] WORDS = {"lock", "thread", "queue", "atomic", "map", "race"};
    private static final int THREADS = 8;
    private static final int WORDS_PER_THREAD = 100_000;

    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> racy = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, Integer> merged = new ConcurrentHashMap<>();

        runThreads(word -> {
            Integer old = racy.get(word);                    // WRONG: two atomic operations ...
            racy.put(word, old == null ? 1 : old + 1);       // ... do not make an atomic pair
        });
        runThreads(word -> merged.merge(word, 1, Integer::sum));   // RIGHT: one atomic compound operation

        int expectedTotal = THREADS * WORDS_PER_THREAD;
        System.out.println("get then put: " + racy + " total " + total(racy) + " of " + expectedTotal);
        System.out.println("merge:        " + merged + " total " + total(merged) + " of " + expectedTotal);
    }

    static void runThreads(Consumer<String> count) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < THREADS; t++) {
            Thread thread = new Thread(() -> {
                for (int i = 0; i < WORDS_PER_THREAD; i++) {
                    count.accept(WORDS[i % WORDS.length]);
                }
            });
            threads.add(thread);
            thread.start();
        }
        for (Thread t : threads) t.join();
    }

    static long total(ConcurrentHashMap<String, Integer> map) {
        return map.reduceValuesToLong(1, Integer::longValue, 0, Long::sum);
    }
}
