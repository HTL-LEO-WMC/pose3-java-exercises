package at.htlleonding.streams;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class Step6Primitives {

    public static void main(String[] args) {
        List<Student> students = Students.sample();

        System.out.println("-- mapToInt and statistics");
        IntSummaryStatistics stats = students.stream().mapToInt(Student::score).summaryStatistics();
        System.out.println("min " + stats.getMin() + ", max " + stats.getMax()
                           + ", average " + Math.round(stats.getAverage() * 100) / 100.0);
        double average = students.stream().mapToInt(Student::score).average().orElse(0.0);
        System.out.println("average again: " + average);

        System.out.println("-- range, boxed, toArray");
        int squaresPrimitive = IntStream.rangeClosed(1, 100).map(i -> i * i).sum();
        int squaresBoxed = Stream.iterate(1, i -> i + 1).limit(100).map(i -> i * i).reduce(0, Integer::sum);
        System.out.println(squaresPrimitive + " == " + squaresBoxed);
        List<Integer> boxed = IntStream.rangeClosed(1, 5).boxed().toList();
        int[] squares = IntStream.rangeClosed(1, 5).map(i -> i * i).toArray();
        System.out.println(boxed + " " + Arrays.toString(squares));
        long factorial = LongStream.rangeClosed(1, 20).reduce(1, (a, b) -> a * b);
        System.out.println("20! = " + factorial);

        System.out.println("-- chars");
        long vowels = "Hello, World!".chars().filter(c -> "AEIOUaeiou".indexOf(c) >= 0).count();
        System.out.println("vowels: " + vowels);
        String initials = students.stream()
                                  .map(Student::name)
                                  .flatMapToInt(name -> name.chars().limit(1))
                                  .mapToObj(c -> String.valueOf((char) c))
                                  .reduce("", String::concat);
        System.out.println("initials: " + initials);
    }
}
