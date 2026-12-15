package at.htlleonding.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Main {

    public static void main(String[] args) {
        System.out.println("Task manager ready");
        step1FromAnonymousToLambda();
        step2MethodReferences();
        step3Scope();
        step4FunctionalInterfaces();
        step5Composition();
        step6CollectionsRevisited();
    }

    static void step1FromAnonymousToLambda() {
        System.out.println("\n== Step 1: anonymous class to lambda ==");
        Adder adder = new Adder();
        System.out.println("verbose: " + adder.addVerbose(2.0, 3.0));
        System.out.println("lambda:  " + adder.add(2.0, 3.0));

        Operation<Integer> multiply = (x, y) -> { return x * y; };     // full form
        Operation<Integer> subtract = (x, y) -> x - y;                 // expression body
        Operation<Integer> typed = (Integer x, Integer y) -> x + y;    // explicit types
        Runnable hello = () -> System.out.println("no parameter");     // empty parentheses
        Function<Integer, Integer> twice = x -> x * 2;                 // one parameter, no parentheses
        System.out.println("multiply: " + multiply.exec(6, 7) + ", subtract: " + subtract.exec(10, 4)
                + ", typed: " + typed.exec(1, 1) + ", twice: " + twice.apply(21));
        hello.run();
    }

    static void step2MethodReferences() {
        System.out.println("\n== Step 2: method references ==");
        Adder adder = new Adder();
        System.out.println("Double::sum: " + adder.addByReference(2.5, 4.0));

        Function<String, Integer> parse = Integer::parseInt;           // 1 static method
        Function<String, String> upper = String::toUpperCase;          // 2 instance method of an arbitrary object
        Consumer<Object> print = System.out::println;                  // 3 instance method of a particular object
        Supplier<List<String>> maker = ArrayList::new;                 // 4 constructor

        List<String> names = maker.get();
        names.add(upper.apply("ada"));
        names.add(upper.apply("grace"));
        print.accept("parsed " + parse.apply("42") + ", names " + names);

        names.forEach(System.out::println);
        names.replaceAll(String::toLowerCase);
        names.sort(String::compareTo);
        System.out.println("after replaceAll and sort: " + names);
    }

    static void step3Scope() {
        System.out.println("\n== Step 3: scope and effectively final ==");
        Adder adder = new Adder();
        System.out.println("captured c: " + adder.addPlus5(2, 3));
        System.out.println("returned: " + adder.addAndRemember(4, 5));

        String prefix = "task: ";                                       // effectively final
        Consumer<Task> show = task -> System.out.println(prefix + task.title());
        Tasks.sample().forEach(show);
    }

    static void step4FunctionalInterfaces() {
        System.out.println("\n== Step 4: functional interfaces ==");
        Operation<Integer> add = (a, b) -> a + b;
        Operation<Integer> loud = add.andThenPrint();
        loud.exec(2, 3);
        System.out.println("first: " + Operation.<String>first().exec("a", "b"));

        Supplier<Task> newTask = () -> new Task("new", Priority.LOW, LocalDate.of(2026, 10, 1), false);
        Consumer<Task> printer = task -> System.out.println("  " + task.title());
        Function<Task, String> toTitle = Task::title;
        Predicate<Task> isHigh = task -> task.priority() == Priority.HIGH;
        BiFunction<String, Integer, String> repeat = (text, n) -> text.repeat(n);
        UnaryOperator<String> shout = text -> text.toUpperCase() + "!";
        IntPredicate isEven = n -> n % 2 == 0;

        System.out.println("supplier: " + newTask.get().title());
        System.out.print("consumer:");
        printer.accept(Tasks.sample().getFirst());
        System.out.println("function: " + toTitle.apply(Tasks.sample().get(1)));
        System.out.println("predicate: " + isHigh.test(Tasks.sample().getFirst()));
        System.out.println("bifunction: " + repeat.apply("ab", 3) + ", unary: " + shout.apply("done")
                + ", int predicate: " + isEven.test(4));

        TaskFilter high = task -> task.priority() == Priority.HIGH;
        TaskFilter openAndHigh = TaskFilter.open().and(high);
        for (Task task : Tasks.sample()) {
            if (openAndHigh.keep(task)) {
                System.out.println("  open and high: " + task.title());
            }
        }
    }

    static void step5Composition() {
        System.out.println("\n== Step 5: composition ==");
        Predicate<Task> open = task -> !task.done();
        Predicate<Task> urgent = task -> !task.due().isAfter(LocalDate.of(2026, 9, 24));
        Predicate<Task> high = task -> task.priority() == Priority.HIGH;
        Predicate<Task> needsAttention = open.and(urgent.or(high));
        Predicate<Task> canWait = needsAttention.negate();

        Function<Task, String> title = Task::title;
        Function<String, String> trim = String::trim;
        Function<Task, Integer> titleLength = title.andThen(trim).andThen(String::length);

        List<Task> tasks = Tasks.sample();
        for (Task task : tasks) {
            if (needsAttention.test(task)) {
                System.out.println("  attention: " + task.title() + " (" + titleLength.apply(task) + ")");
            }
        }
        List<String> waiting = new ArrayList<>();
        for (Task task : tasks) {
            if (canWait.test(task)) {
                waiting.add(task.title());
            }
        }
        System.out.println("  can wait: " + waiting);

        Comparator<Task> order = Comparator.comparing(Task::priority)
                                           .thenComparing(Task::due)
                                           .reversed();
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(order);
        System.out.println("  first by priority desc, due desc: " + sorted.getFirst().title());
    }

    static void step6CollectionsRevisited() {
        System.out.println("\n== Step 6: the collection methods, readable now ==");
        List<Task> tasks = new ArrayList<>(Tasks.sample());
        tasks.removeIf(Task::done);                                    // Predicate<Task>
        System.out.println("open tasks: " + tasks.size());
        tasks.replaceAll(task -> task.priority() == Priority.LOW ? task.markDone() : task);   // UnaryOperator<Task>
        tasks.forEach(task -> System.out.println("  " + task.title() + " done=" + task.done()));  // Consumer<Task>

        Map<Priority, List<String>> byPriority = new HashMap<>();
        for (Task task : Tasks.sample()) {
            byPriority.computeIfAbsent(task.priority(), p -> new ArrayList<>()).add(task.title());   // Function<K, V>
        }
        byPriority.forEach((priority, titles) -> System.out.println("  " + priority + " -> " + titles));   // BiConsumer

        Map<Priority, Integer> counts = new HashMap<>();
        for (Task task : Tasks.sample()) {
            counts.merge(task.priority(), 1, Integer::sum);            // BiFunction<V, V, V>
        }
        System.out.println("  counts: " + counts);

        Queue<Task> byDue = new PriorityQueue<>(Comparator.comparing(Task::due));   // Comparator<Task>
        byDue.addAll(Tasks.sample());
        System.out.println("  next due: " + byDue.poll().title());

        new Thread(() -> System.out.println("  running in " + Thread.currentThread().getName()), "worker").start();
    }
}
