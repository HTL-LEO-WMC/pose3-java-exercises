package at.htlleonding.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public final class Students {

    private Students() { }

    public static List<Student> sample() {
        return List.of(
                new Student("Alice", "4AHIF", "Linz", 59, List.of("Java", "Math")),
                new Student("Bob", "4AHIF", "Wels", 71, List.of("Java", "English")),
                new Student("Charlie", "4BHIF", "Linz", 92, List.of("Java", "Math", "Physics")),
                new Student("Diana", "4BHIF", "Steyr", 43, List.of("English")),
                new Student("Emilie", "4AHIF", "Linz", 85, List.of("Math", "Physics")),
                new Student("Frank", "4BHIF", "Wels", 17, List.of("Java")),
                new Student("Grace", "4AHIF", "Leonding", 88, List.of("Java", "Math")),
                new Student("Heinz", "4BHIF", "Linz", 66, List.of("Physics", "English")));
    }

    // step 8: the same students from students.csv, one line per student, first line is the header
    public static List<Student> load(Path csv) throws IOException {
        try (Stream<String> lines = Files.lines(csv)) {
            return lines.skip(1)
                        .filter(line -> !line.isBlank())
                        .map(Students::parse)
                        .toList();
        }
    }

    static Student parse(String line) {
        String[] fields = line.split(";");
        return new Student(fields[0], fields[1], fields[2],
                           Integer.parseInt(fields[3]), List.of(fields[4].split(",")));
    }
}
