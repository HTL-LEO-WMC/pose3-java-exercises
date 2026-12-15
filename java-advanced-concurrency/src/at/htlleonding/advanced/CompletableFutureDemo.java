package at.htlleonding.advanced;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Step: composing two asynchronous results without blocking in between. */
public class CompletableFutureDemo {

    public static void main(String[] args) {
        try (ExecutorService io = Executors.newVirtualThreadPerTaskExecutor()) {
            long start = System.nanoTime();

            CompletableFuture<String> user = CompletableFuture.supplyAsync(() -> fetchUser(42), io);
            CompletableFuture<Integer> orders = CompletableFuture.supplyAsync(() -> countOrders(42), io);

            CompletableFuture<String> page = user
                    .thenCombine(orders, (u, c) -> u + " has " + c + " orders")   // when both are done
                    .thenApply(String::toUpperCase)                             // transform
                    .exceptionally(e -> "unavailable: " + e.getMessage());      // recover

            System.out.println("both requests are in flight, main is free");
            System.out.println(page.join());                                    // now we wait
            System.out.printf("took %,d ms, not %,d%n", (System.nanoTime() - start) / 1_000_000, 300 + 500);

            CompletableFuture<String> broken = CompletableFuture
                    .supplyAsync(() -> { throw new IllegalStateException("database down"); }, io)
                    .thenApply(Object::toString)
                    .exceptionally(e -> "unavailable: " + e.getCause().getMessage());
            System.out.println(broken.join());
        }
    }

    static String fetchUser(int id) {
        Watchdog.sleepQuietly(300);
        return "ada";
    }

    static int countOrders(int id) {
        Watchdog.sleepQuietly(500);
        return 3;
    }
}
