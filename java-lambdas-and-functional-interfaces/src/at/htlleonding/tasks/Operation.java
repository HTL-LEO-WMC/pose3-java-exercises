package at.htlleonding.tasks;

public interface Operation<T> {
    T exec(T a, T b);
}
