package at.htlleonding.reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Steps 4 and 5: a test runner that finds and invokes methods it has never seen. */
public class MiniRunner {

    public static void main(String[] args) throws ReflectiveOperationException {
        run(CalculatorTest.class);
    }

    static void run(Class<?> testClass) throws ReflectiveOperationException {
        System.out.println("== running " + testClass.getSimpleName() + " ==");
        Object instance = testClass.getDeclaredConstructor().newInstance();
        List<Method> setUps = new ArrayList<>();
        List<Method> tests = new ArrayList<>();
        for (Method m : testClass.getDeclaredMethods()) {
            if (m.isAnnotationPresent(BeforeEach.class)) {
                setUps.add(m);
            }
            if (m.isAnnotationPresent(Test.class)) {
                tests.add(m);
            }
        }
        tests.sort(Comparator.comparing(Method::getName));
        int passed = 0;
        for (Method test : tests) {
            for (Method setUp : setUps) {
                setUp.setAccessible(true);
                setUp.invoke(instance);
            }
            Class<? extends Throwable> expected = test.getAnnotation(Test.class).expected();
            test.setAccessible(true);
            try {
                test.invoke(instance);
                if (expected == Test.None.class) {
                    System.out.println("PASS " + test.getName());
                    passed++;
                } else {
                    System.out.println("FAIL " + test.getName() + ": expected " + expected.getSimpleName()
                            + " but nothing was thrown");
                }
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (expected.isInstance(cause)) {
                    System.out.println("PASS " + test.getName() + " (threw " + cause.getClass().getSimpleName() + " as expected)");
                    passed++;
                } else {
                    System.out.println("FAIL " + test.getName() + ": " + cause);
                }
            }
        }
        System.out.printf("%d of %d tests passed%n", passed, tests.size());
    }
}
