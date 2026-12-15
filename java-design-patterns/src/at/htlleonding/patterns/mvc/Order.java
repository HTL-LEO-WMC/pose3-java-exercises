package at.htlleonding.patterns.mvc;

import at.htlleonding.patterns.drinks.Drink;
import at.htlleonding.patterns.spotting.PricingStrategy;

import java.util.ArrayList;
import java.util.List;

// Model: data and rules, no UI. Observable through plain Runnables
public class Order {

    private final List<Drink> mItems = new ArrayList<>();
    private final List<Runnable> mListeners = new ArrayList<>();
    private boolean mPaid;
    private PricingStrategy mPricing = PricingStrategy.regular();   // extension 1: Strategy

    public void setPricing(PricingStrategy pricing) {
        mPricing = pricing;
        changed();
    }

    public void addListener(Runnable listener) {
        mListeners.add(listener);
    }

    public void add(Drink drink) {
        if (mPaid) {
            throw new IllegalStateException("order already paid");
        }
        mItems.add(drink);
        changed();
    }

    public void checkout() {
        if (mItems.isEmpty()) {
            throw new IllegalStateException("nothing to pay");
        }
        mPaid = true;
        changed();
    }

    public List<Drink> getItems() {
        return List.copyOf(mItems);
    }

    public double getTotal() {
        double sum = 0;
        for (Drink drink : mItems) {
            sum += mPricing.priceOf(drink);
        }
        return sum;
    }

    public boolean isPaid() {
        return mPaid;
    }

    private void changed() {
        for (Runnable listener : List.copyOf(mListeners)) {
            listener.run();
        }
    }
}
