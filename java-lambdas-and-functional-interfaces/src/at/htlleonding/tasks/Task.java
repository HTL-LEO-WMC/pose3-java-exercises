package at.htlleonding.tasks;

import java.time.LocalDate;

public record Task(String title, Priority priority, LocalDate due, boolean done) {

    public Task markDone() {
        return new Task(title, priority, due, true);
    }
}
