package at.htlleonding.reflection;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Marks a method as a test for the mini runner. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Test {

    /** The exception the test is expected to throw. None means: it must not throw. */
    Class<? extends Throwable> expected() default None.class;

    /** Placeholder for "no exception expected", since an annotation element cannot be null. */
    final class None extends Throwable {
        private None() {
        }
    }
}
