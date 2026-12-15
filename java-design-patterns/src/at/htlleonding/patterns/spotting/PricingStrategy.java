package at.htlleonding.patterns.spotting;

import at.htlleonding.patterns.drinks.Drink;

// Strategy: interchangeable pricing rules behind one interface
public interface PricingStrategy {

    double priceOf(Drink drink);

    static PricingStrategy regular() {
        return Drink::getPrice;
    }

    static PricingStrategy happyHour() {
        return drink -> drink.getPrice() * 0.8;
    }
}
