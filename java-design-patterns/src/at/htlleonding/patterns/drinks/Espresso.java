package at.htlleonding.patterns.drinks;

public class Espresso implements Drink {

    @Override
    public String getName() {
        return "Espresso";
    }

    @Override
    public double getPrice() {
        return 2.80;
    }
}
