package at.htlleonding.generics;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) throws ReflectiveOperationException {
        // Step 2: Box
        Box<Integer> integerBox = new Box<>();
        integerBox.set(5);
        Integer value = integerBox.get();
        System.out.println("box: " + integerBox + " holds " + value);

        // Step 3: Pair, Entry, StringPair
        Pair<String, Integer> age = new Entry<>("Ada", 36);
        StringPair<Double> price = new StringPair<>("coffee", 3.5);
        System.out.println("pair: " + age.getKey() + " is " + age.getValue() + ", " + price);

        // Step 4: Stack
        Stack<String> stack = new Stack<>(2);
        stack.push("first");
        stack.push("second");
        stack.push("third");                       // grows past the initial capacity
        System.out.println("stack: " + stack.pop() + " " + stack.pop() + " " + stack.size());

        // Step 5: bounds
        NaturalNumber<Integer> seven = new NaturalNumber<>(7);
        NaturalNumber<Double> twoAndAHalf = new NaturalNumber<>(2.5);
        System.out.println("bounds: " + seven.isEven() + " " + twoAndAHalf.half()
                + " " + Util.calcWidth(Snapshot.SMALL, Snapshot.LARGE)
                + " " + Util.max(3, 7) + " " + Util.max("pear", "apple"));

        // Step 6: wildcards and PECS
        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.5, 2.5);
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        Util.printAll(ints);
        Util.printAll(List.of("a", "b"));
        System.out.println("sum: " + Util.sumOfList(ints) + " " + Util.sumOfList(doubles));
        Util.addAll(numbers, ints);
        Util.copy(numbers, doubles);
        Util.copy(objects, numbers);
        System.out.println("copied: " + numbers + " " + objects);

        // Step 7: inference and erasure
        Integer fallback = Util.valueOrDefault(null, -1);
        String name = Util.<String, String>valueOrDefault(new Entry<>("k", "v"), "none");
        System.out.println("inferred: " + fallback + " " + name);
        Box<Integer> intBox = new IntBox();
        intBox.set(42);
        System.out.println("intbox: " + intBox.get());

        // Step 8: type token
        Factory<Person> factory = new Factory<>(Person.class);
        Person person = factory.create();
        person.setName("Grace");
        System.out.println("factory: " + factory.typeName() + " " + person
                + " " + factory.isInstance(person) + " " + factory.isInstance("text"));
    }
}
