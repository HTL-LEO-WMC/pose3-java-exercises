package at.htlleonding.patterns.observer;

// Observer: one method, so a lambda qualifies
public interface OrderObserver {

    void update(String event);
}
