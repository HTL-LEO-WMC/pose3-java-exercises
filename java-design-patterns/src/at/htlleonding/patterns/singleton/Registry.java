package at.htlleonding.patterns.singleton;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

// Singleton, lazy AND thread-safe: the initialisation-on-demand holder idiom
public final class Registry {

    private static final AtomicInteger sCreated = new AtomicInteger();

    private final Map<String, String> mEntries = new HashMap<>();

    private Registry() {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        sCreated.incrementAndGet();
    }

    private static class Holder {             // loaded on first access, once, under the JVM's lock
        static final Registry INSTANCE = new Registry();
    }

    public static Registry getMe() {
        return Holder.INSTANCE;
    }

    public static int createdInstances() {
        return sCreated.get();
    }

    public void register(String key, String value) {
        mEntries.put(key, value);
    }

    public String lookup(String key) {
        return mEntries.get(key);
    }
}
