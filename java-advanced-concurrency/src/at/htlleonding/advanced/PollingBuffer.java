package at.htlleonding.advanced;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantLock;

/** Version 3: a lock alone gives mutual exclusion but cannot wait for a state change, so it polls. */
public class PollingBuffer<T> implements Buffer<T> {

    private final Queue<T> mItems = new ArrayDeque<>();
    private final int mCapacity;
    private final ReentrantLock mLock = new ReentrantLock();

    public PollingBuffer(int capacity) {
        mCapacity = capacity;
    }

    @Override
    public void put(T item) throws InterruptedException {
        while (true) {
            mLock.lock();
            try {
                if (mItems.size() < mCapacity) {
                    mItems.add(item);
                    return;                          // done
                }
            } finally {
                mLock.unlock();                      // release before waiting
            }
            Thread.sleep(1);                         // poll: latency or CPU, pick one
        }
    }

    @Override
    public T take() throws InterruptedException {
        while (true) {
            mLock.lock();
            try {
                if (!mItems.isEmpty()) {
                    return mItems.poll();
                }
            } finally {
                mLock.unlock();
            }
            Thread.sleep(1);
        }
    }

    @Override
    public int size() {
        mLock.lock();
        try {
            return mItems.size();
        } finally {
            mLock.unlock();
        }
    }
}
