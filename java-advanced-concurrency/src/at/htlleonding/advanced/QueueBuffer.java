package at.htlleonding.advanced;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/** Version 5: let Doug Lea write it. Three lines of forwarding. */
public class QueueBuffer<T> implements Buffer<T> {

    private final BlockingQueue<T> mQueue;

    public QueueBuffer(int capacity) {
        mQueue = new ArrayBlockingQueue<>(capacity);   // bounded, thread-safe
    }

    @Override
    public void put(T item) throws InterruptedException {
        mQueue.put(item);                              // blocks while full
    }

    @Override
    public T take() throws InterruptedException {
        return mQueue.take();                          // blocks while empty
    }

    @Override
    public int size() {
        return mQueue.size();
    }
}
