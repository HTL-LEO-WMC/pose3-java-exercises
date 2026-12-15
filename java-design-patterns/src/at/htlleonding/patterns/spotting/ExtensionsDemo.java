package at.htlleonding.patterns.spotting;

import at.htlleonding.patterns.mvc.Order;
import at.htlleonding.patterns.mvc.OrderBuilder;

import java.util.Locale;

// The three extensions: Builder, Template Method, Strategy
public class ExtensionsDemo {

    public static void main(String[] args) {
        Order order = new OrderBuilder()
                .espresso().withMilk()
                .tea().withSugar().withSugar()
                .build();

        System.out.print(new PlainReceipt().print(order));

        order.setPricing(PricingStrategy.happyHour());
        System.out.printf(Locale.ROOT, "%-20s %5.2f%n", "happy hour total", order.getTotal());
    }
}
