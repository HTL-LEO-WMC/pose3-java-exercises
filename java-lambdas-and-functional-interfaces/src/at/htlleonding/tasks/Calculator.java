package at.htlleonding.tasks;

public class Calculator {

    public <T> T calculate(T a, T b, Operation<T> op) {
        return op.exec(a, b);
    }
}
