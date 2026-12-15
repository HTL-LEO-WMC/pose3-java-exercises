package at.htlleonding.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Steps 1 to 3 of the exercise: Class objects, members, and the limits of reflection.
 * Each step adds one static method and one call in main.
 */
public class Inspector {

    public static void main(String[] args) throws ReflectiveOperationException {
        System.out.println("Inspector ready");
        step1ClassObjects();
        step2Members();
        step3Limits();
    }

    static void step1ClassObjects() throws ClassNotFoundException {
        System.out.println("== Step 1: Class objects and their names ==");
        Class<?> literal = BaseInterface.class;
        BaseClass obj = new ChildClass("text");
        Class<?> runtime = obj.getClass();
        Class<?> byName = Class.forName("at.htlleonding.reflection.ChildClass");
        System.out.println("literal : " + literal);
        System.out.println("runtime : " + runtime + " (the variable is declared as BaseClass)");
        System.out.println("byName  : " + byName + ", same object as runtime? " + (byName == runtime));
        System.out.printf("  %-14s | %-40s | %s%n", "simple", "canonical", "name");
        printNames(BaseInterface.class);
        printNames(int.class);
        printNames(String[][].class);
        printNames(Map.Entry.class);
        Supplier<String> lambda = () -> "x";
        printNames(lambda.getClass());
        Class<?> cls = ChildClass.class;
        System.out.println("superclass: " + cls.getSuperclass().getSimpleName()
                + ", interfaces: " + Arrays.toString(cls.getInterfaces()));
        System.out.println("package: " + cls.getPackageName() + ", modifiers of ChildClass: '"
                + Modifier.toString(cls.getModifiers()) + "', BaseClass abstract? "
                + Modifier.isAbstract(BaseClass.class.getModifiers()));
    }

    static void printNames(Class<?> c) {
        System.out.printf("  %-14s | %-40s | %s%n", "'" + c.getSimpleName() + "'", c.getCanonicalName(), c.getName());
    }

    static void step2Members() throws ReflectiveOperationException {
        System.out.println("== Step 2: constructors, methods, fields ==");
        Class<?> cls = ChildClass.class;
        System.out.println("getMethods()         : " + names(cls.getMethods()));
        System.out.println("getDeclaredMethods() : " + names(cls.getDeclaredMethods()));
        Constructor<?> ctor = cls.getDeclaredConstructor(String.class);
        Object instance = ctor.newInstance("built by reflection");
        Method getText = cls.getMethod("getText");
        System.out.println("getText() -> " + getText.invoke(instance));
        Method process = cls.getDeclaredMethod("processData", int.class);
        process.invoke(instance, 42);
        Method calc = cls.getDeclaredMethod("calculate");
        try {
            calc.invoke(instance);
        } catch (IllegalAccessException e) {
            System.out.println("calculate(): " + e.getClass().getSimpleName() + ", it is private");
        }
        calc.setAccessible(true);
        calc.invoke(instance);
        Field text = cls.getDeclaredField("mText");
        System.out.println("field mText: type " + text.getType().getSimpleName()
                + ", final? " + Modifier.isFinal(text.getModifiers()));
        text.setAccessible(true);
        System.out.println("mText = " + text.get(instance));
        text.set(instance, "changed through reflection");
        System.out.println("after set: getText() -> " + getText.invoke(instance));
        for (Method m : cls.getDeclaredMethods()) {
            System.out.printf("  %-9s %-12s %d params, returns %s%n", Modifier.toString(m.getModifiers()),
                    m.getName(), m.getParameterCount(), m.getReturnType().getSimpleName());
        }
        ChildClass typed = ChildClass.class.getDeclaredConstructor(String.class).newInstance("typed");
        System.out.println("typed instance via the class literal: " + typed.getText());
    }

    static void step3Limits() throws ReflectiveOperationException {
        System.out.println("== Step 3: the module border and the exception family ==");
        try {
            Field value = String.class.getDeclaredField("value");
            value.setAccessible(true);
            System.out.println("String.value is accessible, this should not happen");
        } catch (InaccessibleObjectException e) {
            System.out.println("InaccessibleObjectException: " + e.getMessage());
        }
        try {
            Class.forName("at.htlleonding.reflection.DoesNotExist");
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: " + e.getMessage());
        }
        try {
            ChildClass.class.getMethod("nope");
        } catch (NoSuchMethodException e) {
            System.out.println("NoSuchMethodException: " + e.getMessage());
        }
        try {
            BaseClass.class.getDeclaredConstructor().newInstance();
        } catch (InstantiationException e) {
            System.out.println("InstantiationException: BaseClass is abstract");
        }
        ChildClass instance = new ChildClass("x");
        Method explode = ChildClass.class.getDeclaredMethod("explode");
        try {
            explode.invoke(instance);
        } catch (InvocationTargetException e) {
            System.out.println("InvocationTargetException, the cause is: " + e.getCause());
        }
        try {
            ChildClass.class.getMethod("getText").invoke(instance, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }
    }

    /** The names of the given methods, sorted, so the output is stable between runs. */
    static String names(Method[] methods) {
        return Arrays.stream(methods).map(Method::getName).sorted().distinct().toList().toString();
    }
}
