package at.htlleonding.patterns.spotting;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Milk;
import at.htlleonding.patterns.drinks.Tea;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.List;

// Six GoF patterns that were in your code all along
public class JdkPatterns {

    public static void main(String[] args) throws IOException {
        Drink[] ordered = { new Tea(), new Espresso(), new Milk(new Espresso()) };

        List<Drink> menu = new ArrayList<>(Arrays.asList(ordered));         // PATTERN: Adapter, array as List

        menu.sort(Comparator.comparingDouble(Drink::getPrice));             // PATTERN: Strategy, the comparator

        StringBuilder receipt = new StringBuilder();                        // PATTERN: Builder
        for (Drink drink : menu) {                                          // PATTERN: Iterator, behind for-each
            receipt.append(String.format(Locale.ROOT, "%-22s %5.2f%n", drink.getName(), drink.getPrice()));
        }
        receipt.append(String.format(Locale.ROOT, "%-22s %5.2f%n", "total", total(menu)));
        System.out.print(receipt);

        List<String> names = new AbstractList<>() {                         // PATTERN: Template Method
            @Override public String get(int index) { return menu.get(index).getName(); }
            @Override public int size() { return menu.size(); }
        };
        System.out.println("contains Tea: " + names.contains("Tea"));      // contains() written by AbstractList

        String orders = Files.readString(Path.of("orders.txt"));            // PATTERN: Facade over streams and charsets
        System.out.println("orders on file: " + orders.lines().count());
    }

    static double total(List<Drink> drinks) {
        double sum = 0;
        for (Drink drink : drinks) {
            sum += drink.getPrice();
        }
        return sum;
    }
}
