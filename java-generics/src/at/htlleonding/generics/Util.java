package at.htlleonding.generics;

import java.util.Collection;
import java.util.List;

public final class Util {

    private Util() { }

    // Step 5: a multiple bound, T must be an enum AND an IFrame
    public static <T extends Enum<T> & IFrame> int calcWidth(T first, T second) {
        return first.getWidth() + second.getWidth();
    }

    // Step 5: the recursive bound, "T can be compared with other Ts"
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // Step 6: unbounded wildcard, only Object's methods are available
    public static void printAll(List<?> items) {
        for (Object item : items) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    // Step 6: upper bounded wildcard, a producer we read from
    public static double sumOfList(List<? extends Number> numbers) {
        double sum = 0.0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Step 6: lower bounded wildcard, a consumer we write into
    public static <T> void addAll(Collection<? super T> destination, Collection<T> source) {
        for (T item : source) {
            destination.add(item);
        }
    }

    // Step 6: PECS in one signature, producer extends, consumer super
    public static <T> void copy(List<? super T> destination, List<? extends T> source) {
        for (T item : source) {
            destination.add(item);
        }
    }

    // Step 7: a generic method with two type parameters, inferred at the call
    public static <K, V> V valueOrDefault(Pair<K, V> pair, V fallback) {
        return pair == null || pair.getValue() == null ? fallback : pair.getValue();
    }
}
