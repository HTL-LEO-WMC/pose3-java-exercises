package at.htlleonding.errors;

import java.util.Objects;

// Step 6: standard exceptions guard the contract of a record
public record Student(String name, int age, int grade) {

    public Student {
        Objects.requireNonNull(name, "name must not be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("age out of range: " + age);
        }
        if (grade < 1 || grade > 5) {
            throw new IllegalArgumentException("grade must be 1 to 5, was " + grade);
        }
    }
}
