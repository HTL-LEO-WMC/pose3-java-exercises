package at.htlleonding.advanced;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/** Extension: a read-mostly cache, many readers at once, one writer alone. */
public class PriceCache {
    private final Map<String, Integer> mPrices = new HashMap<>();
    private final ReadWriteLock mLock = new ReentrantReadWriteLock();

    public Integer get(String item) {
        mLock.readLock().lock();                   // many readers at once
        try {
            return mPrices.get(item);
        } finally {
            mLock.readLock().unlock();
        }
    }

    public void put(String item, int price) {
        mLock.writeLock().lock();                  // one writer, no readers
        try {
            mPrices.put(item, price);
        } finally {
            mLock.writeLock().unlock();
        }
    }
}
