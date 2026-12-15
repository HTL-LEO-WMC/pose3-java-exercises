package at.htlleonding.streams;

import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.TreeSet;

import static java.util.stream.Collectors.*;

public class Step5Collectors {

    public static void main(String[] args) {
        List<Student> students = Students.sample();

        System.out.println("-- toMap, joining, toCollection");
        Map<String, Integer> bestByCity = students.stream()
                .collect(toMap(Student::city, Student::score, Integer::max, TreeMap::new));
        System.out.println(bestByCity);
        String csv = students.stream().map(Student::name).collect(joining(", ", "[", "]"));
        System.out.println(csv);
        TreeSet<String> courses = students.stream()
                .flatMap(s -> s.courses().stream())
                .collect(toCollection(TreeSet::new));
        System.out.println(courses);

        System.out.println("-- groupingBy, partitioningBy");
        Map<String, List<String>> namesByClass = students.stream()
                .collect(groupingBy(Student::className, TreeMap::new, mapping(Student::name, toList())));
        System.out.println(namesByClass);
        Map<Boolean, Long> passedCount = students.stream()
                .collect(partitioningBy(Student::passed, counting()));
        System.out.println(passedCount);

        System.out.println("-- downstream collectors");
        Map<Integer, Double> averageByBand = students.stream()
                .collect(groupingBy(Student::gradeBand, TreeMap::new, averagingInt(Student::score)));
        System.out.println(averageByBand);
        Map<String, Optional<Student>> bestByClass = students.stream()
                .collect(groupingBy(Student::className, TreeMap::new,
                                    maxBy(Comparator.comparingInt(Student::score))));
        bestByClass.forEach((cls, s) -> System.out.println(cls + ": " + s.map(Student::name).orElse("-")));

        IntSummaryStatistics stats = students.stream().collect(summarizingInt(Student::score));
        System.out.println("count " + stats.getCount() + ", min " + stats.getMin()
                           + ", max " + stats.getMax() + ", sum " + stats.getSum()
                           + ", average " + Math.round(stats.getAverage() * 100) / 100.0);
    }
}
