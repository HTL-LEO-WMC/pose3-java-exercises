package at.htlleonding.advanced;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/** Version 2, broken on purpose: the mutex is taken BEFORE the slot semaphore. Deadlocks when the buffer fills. */
public class BrokenSemaphoreBuffer<T> implements Buffer<T> {

    private final Queue<T> mItems = new ArrayDeque<>();
    private final Semaphore mEmptySlots;
    private final Semaphore mFullSlots = new Semaphore(0);
    private final Semaphore mMutex = new Semaphore(1);

    public BrokenSemaphoreBuffer(int capacity) {
        mEmptySlots = new Semaphore(capacity);
    }

    @Override
    public void put(T item) throws InterruptedException {
        mMutex.acquire();                      // WRONG ORDER: holding the mutex ...
        try {
            mEmptySlots.acquire();             // ... while waiting for a slot that only a consumer can free
            mItems.add(item);
        } finally {
            mMutex.release();
        }
        mFullSlots.release();
    }

    @Override
    public T take() throws InterruptedException {
        mFullSlots.acquire();
        T item;
        mMutex.acquire();                      // the consumer needs the mutex the producer holds: deadlock
        try {
            item = mItems.poll();
        } finally {
            mMutex.release();
        }
        mEmptySlots.release();
        return item;
    }

    @Override
    public int size() {
        return mFullSlots.availablePermits();
    }
}
