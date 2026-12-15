package at.htlleonding.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Gatherers;

import static java.util.stream.Collectors.*;

public class Extensions {

    // extension 1: the best student of one class, or nobody
    static Optional<Student> bestOf(List<Student> students, String className) {
        return students.stream()
                       .filter(s -> s.className().equals(className))
                       .max(Comparator.comparingInt(Student::score));
    }

    // extension 2: how many students take each course, most popular first
    static List<Map.Entry<String, Long>> courseRanking(List<Student> students) {
        return students.stream()
                       .flatMap(s -> s.courses().stream())
                       .collect(groupingBy(c -> c, counting()))
                       .entrySet().stream()
                       .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.comparingByKey()))
                       .toList();
    }

    // extension 3: a moving average over the scores, Java 24 gatherers
    static List<Double> movingAverage(List<Student> students, int window) {
        return students.stream()
                       .map(Student::score)
                       .gather(Gatherers.windowSliding(window))
                       .map(w -> w.stream().mapToInt(Integer::intValue).average().orElse(0.0))
                       .toList();
    }

    public static void main(String[] args) {
        List<Student> students = Students.sample();
        System.out.println(bestOf(students, "4AHIF").map(Student::name).orElse("nobody"));
        System.out.println(bestOf(students, "5AHIF").map(Student::name).orElse("nobody"));
        System.out.println(courseRanking(students));
        System.out.println(movingAverage(students, 3));
    }
}
