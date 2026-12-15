package at.htlleonding.errors;

// Step 1: the Throwable family, provoked on purpose. Run with an argument: stack, divide, index
public class Crash {

    static int depth(int n) {
        return depth(n + 1);          // no base case: StackOverflowError
    }

    public static void main(String[] args) {
        String which = args.length > 0 ? args[0] : "divide";
        switch (which) {
            case "stack" -> System.out.println(depth(0));
            case "divide" -> System.out.println(10 / Integer.parseInt("0"));
            case "index" -> System.out.println(args[5]);
            default -> System.out.println("unknown: " + which);
        }
    }
}
