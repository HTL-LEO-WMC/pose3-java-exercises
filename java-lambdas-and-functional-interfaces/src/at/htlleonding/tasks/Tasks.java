package at.htlleonding.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tasks {

    public static List<Task> sample() {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("write report", Priority.HIGH, LocalDate.of(2026, 9, 25), false));
        tasks.add(new Task("buy milk", Priority.LOW, LocalDate.of(2026, 9, 23), true));
        tasks.add(new Task("fix bug 42", Priority.HIGH, LocalDate.of(2026, 9, 24), false));
        tasks.add(new Task("call grandma", Priority.MEDIUM, LocalDate.of(2026, 9, 28), false));
        tasks.add(new Task("water plants", Priority.LOW, LocalDate.of(2026, 9, 23), false));
        return tasks;
    }
}
