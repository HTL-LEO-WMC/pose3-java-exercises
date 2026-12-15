package at.htlleonding.tasks;

@FunctionalInterface
public interface Operation<T> {

    T exec(T a, T b);                          // the ONE abstract method

    default Operation<T> andThenPrint() {      // default methods are allowed
        return (a, b) -> {
            T result = exec(a, b);
            System.out.println("result: " + result);
            return result;
        };
    }

    static <T> Operation<T> first() {          // static methods are allowed
        return (a, b) -> a;
    }
}
