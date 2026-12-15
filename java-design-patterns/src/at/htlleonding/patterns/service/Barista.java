package at.htlleonding.patterns.service;

import at.htlleonding.patterns.drinks.Drink;

// Client: knows only the interfaces, the family is injected
public class Barista {

    private final ServiceFactory mFactory;

    public Barista(ServiceFactory factory) {
        mFactory = factory;
    }

    public void serve(Drink drink) {
        Cup cup = mFactory.createCup();
        Spoon spoon = mFactory.createSpoon();
        System.out.printf("%s in %s with %s%n", drink.getName(), cup.describe(), spoon.describe());
    }
}
