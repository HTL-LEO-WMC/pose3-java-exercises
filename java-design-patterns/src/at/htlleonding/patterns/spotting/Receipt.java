package at.htlleonding.patterns.spotting;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.mvc.Order;

import java.util.Locale;

// Template Method: the skeleton is final, the three steps are hooks
public abstract class Receipt {

    public final String print(Order order) {
        StringBuilder text = new StringBuilder();
        text.append(header());
        for (Drink drink : order.getItems()) {
            text.append(line(drink));
        }
        text.append(footer(order.getTotal()));
        return text.toString();
    }

    protected abstract String header();

    protected String line(Drink drink) {
        return String.format(Locale.ROOT, "%-20s %5.2f%n", drink.getName(), drink.getPrice());
    }

    protected abstract String footer(double total);
}
