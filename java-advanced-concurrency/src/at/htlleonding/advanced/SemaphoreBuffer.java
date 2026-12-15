package at.htlleonding.advanced;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Semaphore;

/** Version 2: Dijkstra's solution, two counting semaphores and a binary one as the mutex. */
public class SemaphoreBuffer<T> implements Buffer<T> {

    private final Queue<T> mItems = new ArrayDeque<>();
    private final Semaphore mEmptySlots;                     // permits: free slots
    private final Semaphore mFullSlots = new Semaphore(0);   // permits: items present
    private final Semaphore mMutex = new Semaphore(1);       // one permit: mutual exclusion

    public SemaphoreBuffer(int capacity) {
        mEmptySlots = new Semaphore(capacity);
    }

    @Override
    public void put(T item) throws InterruptedException {
        mEmptySlots.acquire();                 // 1: wait for a free slot, no lock held
        mMutex.acquire();                      // 2: then the short critical section
        try {
            mItems.add(item);
        } finally {
            mMutex.release();
        }
        mFullSlots.release();                  // 3: one more item for the consumers
    }

    @Override
    public T take() throws InterruptedException {
        mFullSlots.acquire();                  // wait for an item
        T item;
        mMutex.acquire();
        try {
            item = mItems.poll();
        } finally {
            mMutex.release();
        }
        mEmptySlots.release();                 // one more slot for the producers
        return item;
    }

    @Override
    public int size() {
        return mFullSlots.availablePermits();
    }
}
