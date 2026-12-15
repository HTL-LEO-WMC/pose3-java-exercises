package at.htlleonding.patterns.singleton;

import java.util.concurrent.atomic.AtomicInteger;

// Singleton, lazy and NOT thread-safe: the if is a race, kept on purpose for the demo
public final class LazyConfig {

    private static final AtomicInteger sCreated = new AtomicInteger();
    private static LazyConfig mMe;

    private LazyConfig() {
        try {
            Thread.sleep(20);                 // widens the race so that the demo shows it
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        sCreated.incrementAndGet();
    }

    public static LazyConfig getMe() {
        if (mMe == null) {                    // two threads may both see null here
            mMe = new LazyConfig();
        }
        return mMe;
    }

    public static int createdInstances() {
        return sCreated.get();
    }
}
