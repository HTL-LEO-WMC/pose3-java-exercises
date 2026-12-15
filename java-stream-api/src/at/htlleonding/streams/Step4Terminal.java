package at.htlleonding.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Step4Terminal {

    public static void main(String[] args) {
        List<Student> students = Students.sample();

        System.out.println("-- forEach, count, reduce");
        students.stream().filter(Student::passed).forEach(s -> System.out.println(s.name() + " " + s.score()));
        long passed = students.stream().filter(Student::passed).count();
        int total = students.stream().map(Student::score).reduce(0, Integer::sum);
        Optional<Integer> best = students.stream().map(Student::score).reduce(Integer::max);
        System.out.println("passed: " + passed + ", total: " + total + ", best: " + best.orElse(0));

        System.out.println("-- matching");
        boolean anyFailed = students.stream().anyMatch(s -> !s.passed());
        boolean allFromLinz = students.stream().allMatch(s -> s.city().equals("Linz"));
        boolean nobodyZero = students.stream().noneMatch(s -> s.score() == 0);
        System.out.println("anyFailed: " + anyFailed + ", allFromLinz: " + allFromLinz + ", nobodyZero: " + nobodyZero);

        System.out.println("-- Optional");
        Optional<Student> top = students.stream().max(Comparator.comparingInt(Student::score));
        System.out.println("top: " + top.map(Student::name).orElse("nobody"));
        Optional<Student> perfect = students.stream().filter(s -> s.score() == 100).findFirst();
        System.out.println("perfect: " + perfect.map(Student::name).orElse("nobody has 100"));
        perfect.ifPresent(s -> System.out.println("never printed"));
    }
}
