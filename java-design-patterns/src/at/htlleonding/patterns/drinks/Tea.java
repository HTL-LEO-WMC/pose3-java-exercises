package at.htlleonding.patterns.drinks;

public class Tea implements Drink {

    @Override
    public String getName() {
        return "Tea";
    }

    @Override
    public double getPrice() {
        return 3.20;
    }
}
