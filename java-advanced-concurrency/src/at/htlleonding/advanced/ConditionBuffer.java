package at.htlleonding.advanced;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/** Version 4: one lock, two conditions. This is ArrayBlockingQueue from the inside. */
public class ConditionBuffer<T> implements Buffer<T> {

    private final Queue<T> mItems = new ArrayDeque<>();
    private final int mCapacity;
    private final ReentrantLock mLock = new ReentrantLock();
    private final Condition mNotFull = mLock.newCondition();    // producers wait here
    private final Condition mNotEmpty = mLock.newCondition();   // consumers wait here

    public ConditionBuffer(int capacity) {
        mCapacity = capacity;
    }

    @Override
    public void put(T item) throws InterruptedException {
        mLock.lock();
        try {
            while (mItems.size() == mCapacity) {
                mNotFull.await();                  // releases the lock, sleeps
            }
            mItems.add(item);
            mNotEmpty.signal();                    // wake ONE consumer
        } finally {
            mLock.unlock();
        }
    }

    @Override
    public T take() throws InterruptedException {
        mLock.lock();
        try {
            while (mItems.isEmpty()) {
                mNotEmpty.await();
            }
            T item = mItems.poll();
            mNotFull.signal();                     // wake ONE producer
            return item;
        } finally {
            mLock.unlock();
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
