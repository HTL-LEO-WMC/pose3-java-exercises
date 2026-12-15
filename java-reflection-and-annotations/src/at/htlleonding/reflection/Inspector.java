package at.htlleonding.reflection;

import java.lang.reflect.Method;

/**
 * Steps 1 to 3 of the exercise: Class objects, members, and the limits of reflection.
 * Each step adds one static method and one call in main.
 */
public class Inspector {

    public static void main(String[] args) throws ReflectiveOperationException {
        System.out.println("Inspector ready");
    }

    /** The names of the given methods, sorted, so the output is stable between runs. */
    static String names(Method[] methods) {
        return java.util.Arrays.stream(methods).map(Method::getName).sorted().distinct().toList().toString();
    }
}
