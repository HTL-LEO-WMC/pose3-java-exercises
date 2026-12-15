package at.htlleonding.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Step1Pipeline {

    // the 2013 way: three loops for one question
    static List<String> namesAboveWithLoop(List<Student> students, int minScore) {
        List<Student> good = new ArrayList<>();
        for (Student s : students) {
            if (s.score() >= minScore) {
                good.add(s);
            }
        }
        good.sort(Comparator.comparingInt(Student::score).reversed());
        List<String> names = new ArrayList<>();
        for (Student s : good) {
            names.add(s.name());
        }
        return names;
    }

    // the same question as a pipeline: source, two stateless and one stateful intermediate, terminal
    static List<String> namesAbove(List<Student> students, int minScore) {
        return students.stream()
                       .filter(s -> s.score() >= minScore)
                       .sorted(Comparator.comparingInt(Student::score).reversed())
                       .map(Student::name)
                       .toList();
    }

    public static void main(String[] args) {
        List<Student> students = Students.sample();
        System.out.println("loop:   " + namesAboveWithLoop(students, 70));
        System.out.println("stream: " + namesAbove(students, 70));
    }
}
