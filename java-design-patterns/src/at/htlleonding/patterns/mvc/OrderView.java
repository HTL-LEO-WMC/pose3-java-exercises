package at.htlleonding.patterns.mvc;

import at.htlleonding.patterns.drinks.Drink;

import java.util.Locale;
import java.util.function.Consumer;

// View: renders the model, offers hooks for user actions, knows nothing about business rules
public class OrderView {

    private Consumer<String> mOnAdd = name -> { };
    private Runnable mOnCheckout = () -> { };

    public void onAdd(Consumer<String> handler) {
        mOnAdd = handler;
    }

    public void onCheckout(Runnable handler) {
        mOnCheckout = handler;
    }

    public void render(Order order) {
        System.out.println("---- your order ----");
        for (Drink drink : order.getItems()) {
            System.out.printf(Locale.ROOT, "  %-20s %5.2f%n", drink.getName(), drink.getPrice());
        }
        System.out.printf(Locale.ROOT, "  %-20s %5.2f%s%n", "total", order.getTotal(), order.isPaid() ? "  PAID" : "");
    }

    public void showError(String message) {
        System.out.println("  !! " + message);
    }

    // stands in for a button click or a typed command
    public void simulateInput(String command) {
        System.out.println("> " + command);
        if (command.startsWith("add ")) {
            mOnAdd.accept(command.substring(4).trim());
        } else if (command.equals("checkout")) {
            mOnCheckout.run();
        } else {
            showError("unknown command: " + command);
        }
    }
}
