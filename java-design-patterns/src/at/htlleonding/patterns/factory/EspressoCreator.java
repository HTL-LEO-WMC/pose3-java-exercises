package at.htlleonding.patterns.factory;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;

// ConcreteCreator
public class EspressoCreator extends DrinkCreator {

    @Override
    protected Drink createDrink() {
        return new Espresso();
    }
}
