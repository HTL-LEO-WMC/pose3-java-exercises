package at.htlleonding.tasks;

@FunctionalInterface
public interface TaskFilter {

    boolean keep(Task task);

    default TaskFilter and(TaskFilter other) {
        return task -> keep(task) && other.keep(task);
    }

    default TaskFilter negate() {
        return task -> !keep(task);
    }

    static TaskFilter open() {
        return task -> !task.done();
    }
}
