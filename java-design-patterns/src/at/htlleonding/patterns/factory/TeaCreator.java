package at.htlleonding.patterns.factory;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Tea;

// ConcreteCreator
public class TeaCreator extends DrinkCreator {

    @Override
    protected Drink createDrink() {
        return new Tea();
    }
}
