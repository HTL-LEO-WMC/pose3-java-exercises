package at.htlleonding.patterns.mvc;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.drinks.Espresso;
import at.htlleonding.patterns.drinks.Milk;
import at.htlleonding.patterns.drinks.Sugar;
import at.htlleonding.patterns.drinks.Tea;

// Builder: assemble an Order step by step, then build()
public class OrderBuilder {

    private final Order mOrder = new Order();
    private Drink mCurrent;

    public OrderBuilder espresso() {
        finishCurrent();
        mCurrent = new Espresso();
        return this;
    }

    public OrderBuilder tea() {
        finishCurrent();
        mCurrent = new Tea();
        return this;
    }

    public OrderBuilder withMilk() {
        mCurrent = new Milk(mCurrent);
        return this;
    }

    public OrderBuilder withSugar() {
        mCurrent = new Sugar(mCurrent);
        return this;
    }

    public Order build() {
        finishCurrent();
        return mOrder;
    }

    private void finishCurrent() {
        if (mCurrent != null) {
            mOrder.add(mCurrent);
            mCurrent = null;
        }
    }
}
