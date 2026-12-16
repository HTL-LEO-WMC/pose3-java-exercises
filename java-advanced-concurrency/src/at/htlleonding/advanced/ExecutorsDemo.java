package at.htlleonding.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/** Step: a fixed pool, Callable tasks, Futures, and the exception that comes out of get(). */
public class ExecutorsDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int cores = Runtime.getRuntime().availableProcessors();
        long start = System.nanoTime();

        try (ExecutorService pool = Executors.newFixedThreadPool(cores)) {   // close() = shutdown + await
            List<Future<Integer>> results = new ArrayList<>();
            int chunk = 250_000;
            for (int i = 0; i < 16; i++) {
                int from = i * chunk;
                Callable<Integer> task = () -> countPrimes(from, from + chunk);   // returns a value
                results.add(pool.submit(task));
            }
            System.out.println("submitted 16 tasks to " + cores + " threads, main continues");

            int total = 0;
            for (Future<Integer> f : results) {
                total += f.get();                                            // blocks until that task is done
            }
            System.out.printf("primes below %,d: %,d in %,d ms%n", 16 * chunk, total, (System.nanoTime() - start) / 1_000_000);

            Future<Integer> failing = pool.submit(() -> Integer.parseInt("not a number"));
            try {
                failing.get();
            } catch (ExecutionException e) {
                System.out.println("task failed with " + e.getCause());   // the real exception is the cause
            }
        }
        System.out.println("pool is shut down, JVM can exit");
    }

    static int countPrimes(int from, int to) {
        int count = 0;
        for (int n = Math.max(from, 2); n < to; n++) {
            boolean prime = true;
            for (int d = 2; (long) d * d <= n; d++) {
                if (n % d == 0) { prime = false; break; }
            }
            if (prime) count++;
        }
        return count;
    }
}
