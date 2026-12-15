package at.htlleonding.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

// The optional extensions. Not called from Main, so the main output stays as on the slides.
public class Extensions {

    static void extension1This() {
        class Counter {
            private int mCount = 0;

            Runnable lambda = () -> {
                mCount++;
                System.out.println("lambda sees " + this.getClass().getSimpleName());
            };

            Runnable anonymous = new Runnable() {
                @Override
                public void run() {
                    mCount++;
                    System.out.println("anonymous sees " + this.getClass().getName());
                }
            };
        }
        Counter counter = new Counter();
        counter.lambda.run();
        counter.anonymous.run();
        System.out.println("count " + counter.mCount);
        System.out.println(counter.lambda.getClass());
    }

    static void extension2Currying() {
        Function<Integer, Function<Integer, Integer>> add = a -> b -> a + b;
        Function<Integer, Integer> add5 = add.apply(5);
        System.out.println("add5(3) = " + add5.apply(3));

        Function<Priority, Predicate<Task>> withPriority = p -> task -> task.priority() == p;
        Predicate<Task> isLow = withPriority.apply(Priority.LOW);
        for (Task task : Tasks.sample()) {
            if (isLow.test(task)) {
                System.out.println("  low: " + task.title());
            }
        }
    }

    // Extension 3: the Stream API by hand
    static <T> void forEach(Iterable<T> items, Consumer<? super T> action) {
        for (T item : items) {
            action.accept(item);
        }
    }

    static <T> List<T> filter(Iterable<T> items, Predicate<? super T> keep) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (keep.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    static <T, R> List<R> map(Iterable<T> items, Function<? super T, ? extends R> f) {
        List<R> result = new ArrayList<>();
        for (T item : items) {
            result.add(f.apply(item));
        }
        return result;
    }

    public static void main(String[] args) {
        extension1This();
        extension2Currying();
        Predicate<Task> open = task -> !task.done();
        forEach(map(filter(Tasks.sample(), open), Task::title), title -> System.out.println("  open: " + title));
    }
}
