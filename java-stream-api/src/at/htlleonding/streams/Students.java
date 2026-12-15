package at.htlleonding.streams;

import java.util.List;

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
}
