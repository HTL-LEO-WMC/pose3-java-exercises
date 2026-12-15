package at.htlleonding.patterns.singleton;

import java.util.HashMap;
import java.util.Map;

// Singleton as an enum: one constant, private constructor implied, thread-safe, serialization-proof
public enum PriceList {
    INSTANCE;

    private final Map<String, Double> mPrices = new HashMap<>();

    PriceList() {
        mPrices.put("espresso", 2.80);
        mPrices.put("tea", 3.20);
        mPrices.put("milk", 0.50);
        mPrices.put("sugar", 0.20);
    }

    public double priceOf(String item) {
        Double price = mPrices.get(item.toLowerCase());
        if (price == null) {
            throw new IllegalArgumentException("unknown item: " + item);
        }
        return price;
    }
}
