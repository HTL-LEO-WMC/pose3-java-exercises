package at.htlleonding.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Step3Operations {

    public static void main(String[] args) {
        List<Student> students = Students.sample();

        System.out.println("-- filter, map, flatMap");
        System.out.println(students.stream().filter(s -> s.city().equals("Linz")).map(Student::name).toList());
        System.out.println(students.stream().map(s -> s.name().length()).toList());
        System.out.println(students.stream().flatMap(s -> s.courses().stream()).distinct().sorted().toList());

        System.out.println("-- sorted, distinct, limit, skip");
        System.out.println(students.stream().map(Student::city).distinct().sorted().toList());
        System.out.println(students.stream()
                                   .sorted(Comparator.comparingInt(Student::score).reversed())
                                   .skip(1)
                                   .limit(3)
                                   .map(Student::name)
                                   .toList());

        System.out.println("-- peek");
        List<Integer> result = Stream.of(5, 3, 8, 3, 1)
                                     .sorted()
                                     .distinct()
                                     .skip(1)
                                     .limit(2)
                                     .peek(n -> System.out.println("passing " + n))
                                     .toList();
        System.out.println(result);
    }
}
