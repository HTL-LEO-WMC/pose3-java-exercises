package at.htlleonding.streams;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class Step8Sources {

    public static void main(String[] args) throws IOException {
        System.out.println("-- Files.lines");
        List<Student> fromFile = Students.load(Path.of("students.csv"));
        System.out.println(fromFile.size() + " students from the file, equal to the sample: "
                           + fromFile.equals(Students.sample()));

        System.out.println("-- collections, maps, arrays");
        Map<String, Integer> scores = Map.of("Ada", 90, "Bob", 70, "Cy", 85);
        System.out.println(scores.entrySet().stream()
                                 .filter(e -> e.getValue() > 80)
                                 .map(Map.Entry::getKey)
                                 .sorted()
                                 .toList());
        int[] primes = { 2, 3, 5, 7, 11 };
        System.out.println("max prime: " + Arrays.stream(primes).max().orElse(-1));
        String[] words = "the quick brown fox".split(" ");
        System.out.println(Arrays.stream(words).map(String::toUpperCase).toList());

        System.out.println("-- strings");
        System.out.println("a\nb\nc".lines().map(String::toUpperCase).toList());

        System.out.println("-- values, iterate, generate");
        System.out.println(Stream.of("Apple", "Banana", "Cherry").map(String::length).toList());
        System.out.println(Stream.iterate(0, n -> n + 2).limit(5).toList());
        System.out.println(Stream.iterate(1, n -> n < 100, n -> n * 2).toList());
        System.out.println(Stream.iterate(1, n -> n + 1).takeWhile(n -> n * n < 50).toList());
        System.out.println("random values: " + Stream.generate(Math::random).limit(3).count());
        System.out.println(Stream.concat(Stream.of(1, 2), Stream.of(3)).toList());

        System.out.println("-- Fibonacci");
        List<Long> fibonacci = Stream.iterate(new long[] { 0, 1 }, f -> new long[] { f[1], f[0] + f[1] })
                                     .limit(10)
                                     .map(f -> f[0])
                                     .toList();
        System.out.println(fibonacci);
    }
}
