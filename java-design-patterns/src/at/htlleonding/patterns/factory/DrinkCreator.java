package at.htlleonding.patterns.factory;

import java.util.Locale;
import at.htlleonding.patterns.drinks.Drink;

// Creator: the algorithm is here, the decision which Drink is in the subclasses
public abstract class DrinkCreator {

    protected abstract Drink createDrink();          // the factory method

    public Drink serve() {
        Drink drink = createDrink();
        System.out.printf(Locale.ROOT, "Preparing %s ... %.2f EUR%n", drink.getName(), drink.getPrice());
        return drink;
    }
}
