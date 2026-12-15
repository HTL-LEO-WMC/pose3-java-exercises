package at.htlleonding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Step7Parallel {

    static long timeMs(Runnable work) {
        long start = System.nanoTime();
        work.run();
        return (System.nanoTime() - start) / 1_000_000;
    }

    public static void main(String[] args) {
        List<Integer> big = IntStream.range(0, 5_000_000).boxed().toList();

        for (int round = 0; round < 3; round++) {                 // warm-up: let the JIT compile first
            big.stream().mapToLong(i -> i).sum();
            big.parallelStream().mapToLong(i -> i).sum();
        }

        System.out.println("-- boxed list, cheap work per element");
        long sequential = timeMs(() -> big.stream().mapToLong(i -> i).sum());
        long parallel = timeMs(() -> big.parallelStream().mapToLong(i -> i).sum());
        System.out.println("sequential " + sequential + " ms, parallel " + parallel + " ms");

        System.out.println("-- expensive work per element");
        long slowSequential = timeMs(() -> big.stream().mapToDouble(i -> Math.sqrt(i) * Math.sin(i)).sum());
        long slowParallel = timeMs(() -> big.parallelStream().mapToDouble(i -> Math.sqrt(i) * Math.sin(i)).sum());
        System.out.println("sequential " + slowSequential + " ms, parallel " + slowParallel + " ms");

        System.out.println("-- shared state: the bug");
        List<Integer> shared = new ArrayList<>();
        try {
            IntStream.range(0, 100_000).parallel().forEach(shared::add);      // a race on the ArrayList
            System.out.println("added 100000, size is " + shared.size());
        } catch (RuntimeException e) {
            System.out.println("crashed with " + e.getClass().getSimpleName());
        }
        List<Integer> collected = IntStream.range(0, 100_000).parallel().boxed().collect(Collectors.toList());
        System.out.println("collect instead: size is " + collected.size());
    }
}
