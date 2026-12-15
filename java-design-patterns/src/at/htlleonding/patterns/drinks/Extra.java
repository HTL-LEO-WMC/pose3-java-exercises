package at.htlleonding.patterns.drinks;

// Decorator: wraps a Drink, forwards everything, subclasses change what they add
public abstract class Extra implements Drink {

    protected final Drink mDrink;

    protected Extra(Drink drink) {
        mDrink = drink;
    }

    @Override
    public String getName() {
        return mDrink.getName();
    }

    @Override
    public double getPrice() {
        return mDrink.getPrice();
    }
}
