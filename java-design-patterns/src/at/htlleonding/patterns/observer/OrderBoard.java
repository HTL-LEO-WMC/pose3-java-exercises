package at.htlleonding.patterns.observer;

import java.util.ArrayList;
import java.util.List;

// Subject: keeps the observers, pushes events to them
public class OrderBoard {

    private final List<OrderObserver> mObservers = new ArrayList<>();
    private int mNextNumber = 1;

    public void attach(OrderObserver observer) {
        mObservers.add(observer);
    }

    public void detach(OrderObserver observer) {
        mObservers.remove(observer);
    }

    public int announce(String drinkName) {
        int number = mNextNumber++;
        notifyObservers("order " + number + ": " + drinkName + " ready");
        return number;
    }

    protected void notifyObservers(String event) {
        for (OrderObserver observer : List.copyOf(mObservers)) {   // copy: an observer may detach itself
            observer.update(event);
        }
    }
}
