// Extension: structured concurrency, a PREVIEW feature (JEP 533 in JDK 27). --release must be YOUR JDK's version.
// Compile and run from final-code with:
//   javac --enable-preview --release 27 -d out-preview preview/StructuredDemo.java
//   java --enable-preview -cp out-preview StructuredDemo
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Subtask;

public class StructuredDemo {

    record Response(String user, int orders) { }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        long start = System.nanoTime();
        Response response = load(42);
        System.out.println(response + " in " + (System.nanoTime() - start) / 1_000_000 + " ms");
    }

    static Response load(int id) throws InterruptedException, ExecutionException {
        try (var scope = StructuredTaskScope.open()) {               // default: fail on first error
            Subtask<String> user = scope.fork(() -> fetchUser(id));
            Subtask<Integer> orders = scope.fork(() -> countOrders(id));
            scope.join();                                            // JDK 27: throws ExecutionException
            return new Response(user.get(), orders.get());
        }                                                            // close(): nothing outlives the scope
    }

    static String fetchUser(int id) throws InterruptedException {
        Thread.sleep(300);
        return "ada";
    }

    static int countOrders(int id) throws InterruptedException {
        Thread.sleep(500);
        return 3;
    }
}
