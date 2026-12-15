package at.htlleonding.patterns.decorator;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Milk;
import at.htlleonding.patterns.drinks.Sugar;
import at.htlleonding.patterns.drinks.Tea;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

public class DecoratorDemo {

    public static void main(String[] args) throws IOException {
        Drink order = new Sugar(new Milk(new Espresso()));                 // inside out: the real drink is innermost
        System.out.printf(Locale.ROOT, "%s: %.2f EUR%n", order.getName(), order.getPrice());

        // the same pattern in the JDK: a reader decorating a reader decorating a stream
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream("orders.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Drink drink = parse(line);
                System.out.printf(Locale.ROOT, "%-32s %5.2f EUR%n", drink.getName(), drink.getPrice());
            }
        }
    }

    static Drink parse(String line) {
        String[] parts = line.split(",");
        Drink drink = switch (parts[0].trim()) {
            case "espresso" -> new Espresso();
            case "tea" -> new Tea();
            default -> throw new IllegalArgumentException("unknown drink: " + parts[0]);
        };
        for (int i = 1; i < parts.length; i++) {
            drink = switch (parts[i].trim()) {
                case "milk" -> new Milk(drink);
                case "sugar" -> new Sugar(drink);
                default -> throw new IllegalArgumentException("unknown extra: " + parts[i]);
            };
        }
        return drink;
    }
}
