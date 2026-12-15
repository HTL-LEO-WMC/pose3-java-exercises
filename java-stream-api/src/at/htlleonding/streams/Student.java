package at.htlleonding.streams;

import java.util.List;

public record Student(String name, String className, String city, int score, List<String> courses) {

    public boolean passed() {
        return score >= 50;
    }

    public int gradeBand() {
        return score / 25;          // 0, 1, 2 or 3
    }
}
