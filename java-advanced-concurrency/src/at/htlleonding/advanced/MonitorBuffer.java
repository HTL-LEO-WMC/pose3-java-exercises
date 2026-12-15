package at.htlleonding.advanced;

import java.util.ArrayDeque;
import java.util.Queue;

/** Version 1: one monitor, one wait set, notifyAll. */
public class MonitorBuffer<T> implements Buffer<T> {

    private final Queue<T> mItems = new ArrayDeque<>();
    private final int mCapacity;

    public MonitorBuffer(int capacity) {
        mCapacity = capacity;
    }

    @Override
    public synchronized void put(T item) throws InterruptedException {
        while (mItems.size() == mCapacity) {     // always a while
            wait();                              // releases the monitor, sleeps
        }
        mItems.add(item);
        notifyAll();                             // wake everybody, they recheck
    }

    @Override
    public synchronized T take() throws InterruptedException {
        while (mItems.isEmpty()) {
            wait();
        }
        T item = mItems.poll();
        notifyAll();
        return item;
    }

    @Override
    public synchronized int size() {
        return mItems.size();
    }
}
