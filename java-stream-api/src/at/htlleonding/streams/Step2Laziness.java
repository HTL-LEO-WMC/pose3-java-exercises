package at.htlleonding.streams;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Step2Laziness {

    public static void main(String[] args) {
        System.out.println("-- laziness");
        Stream<String> pipeline = Stream.of("Ada", "Bob", "Cy")
                .filter(s -> {
                    System.out.println("filter " + s);
                    return s.length() == 3;
                })
                .map(s -> {
                    System.out.println("map " + s);
                    return s.toUpperCase();
                });
        System.out.println("nothing printed yet");
        pipeline.forEach(s -> System.out.println("forEach " + s));

        System.out.println("-- short-circuiting");
        Optional<Student> first = Students.sample().stream()
                .peek(s -> System.out.println("checking " + s.name()))
                .filter(s -> s.score() >= 90)
                .findFirst();
        System.out.println("first over 90: " + first.map(Student::name).orElse("nobody"));

        System.out.println("-- single use");
        Stream<Student> once = Students.sample().stream();
        System.out.println("count: " + once.count());
        try {
            once.count();
        } catch (IllegalStateException e) {
            System.out.println("second use: " + e.getMessage());
        }

        System.out.println("-- non-interference");
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3));
        try {
            numbers.stream().map(i -> 2 * i).forEach(numbers::add);    // the pipeline writes its own source
        } catch (ConcurrentModificationException e) {
            System.out.println("modifying the source: " + e.getClass().getSimpleName());
        }
        List<Integer> source = List.of(1, 2, 3);
        List<Integer> doubled = source.stream().map(i -> 2 * i).toList();
        System.out.println("collect instead: " + doubled);
    }
}
