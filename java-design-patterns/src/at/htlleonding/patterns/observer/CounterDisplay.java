package at.htlleonding.patterns.observer;

// ConcreteObserver
public class CounterDisplay implements OrderObserver {

    private final String mName;

    public CounterDisplay(String name) {
        mName = name;
    }

    @Override
    public void update(String event) {
        System.out.println("[" + mName + "] " + event.toUpperCase());
    }
}
