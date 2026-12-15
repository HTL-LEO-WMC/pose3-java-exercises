package at.htlleonding.threads;

import java.util.ArrayDeque;
import java.util.Queue;

/** Step 8: a bounded buffer with wait and notifyAll, producer and consumer as inner classes. */
public class ProducerConsumer {

    private static final int CAPACITY = 3;
    private static final int ITEMS = 10;

    private final Object mLock = new Object();
    private final Queue<Integer> mBuffer = new ArrayDeque<>();

    class Producer implements Runnable {
        @Override
        public void run() {
            try {
                for (int value = 0; value < ITEMS; value++) {
                    synchronized (mLock) {
                        while (mBuffer.size() == CAPACITY) {       // ALWAYS a while
                            mLock.wait();                          // releases the lock, sleeps
                        }
                        mBuffer.add(value);
                        System.out.println("produced " + value + "  buffer " + mBuffer);
                        mLock.notifyAll();                         // wake the consumers
                    }
                    Thread.sleep(50);                              // outside the lock
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    class Consumer implements Runnable {
        @Override
        public void run() {
            try {
                for (int taken = 0; taken < ITEMS; taken++) {
                    synchronized (mLock) {
                        while (mBuffer.isEmpty()) {
                            mLock.wait();
                        }
                        System.out.println("consumed " + mBuffer.poll());
                        mLock.notifyAll();
                    }
                    Thread.sleep(120);                             // slower than the producer
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ProducerConsumer pc = new ProducerConsumer();
        Thread producer = new Thread(pc.new Producer(), "producer");   // inner class syntax
        Thread consumer = new Thread(pc.new Consumer(), "consumer");
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("done, buffer " + pc.mBuffer);
    }
}
