package at.htlleonding.threads;

/** Step 4: the broken counter, then the same counter with synchronized. */
public class CounterRace {

    static class UnsafeCounter {
        private int mCount = 0;

        public void increment() {
            mCount++;                       // read, add, write: three steps
        }

        public int get() {
            return mCount;
        }
    }

    static class SafeCounter {
        private int mCount = 0;
        private final Object mLock = new Object();

        public void increment() {
            synchronized (mLock) {          // one thread at a time
                mCount++;
            }
        }

        public int get() {
            synchronized (mLock) {          // reads need the lock too, for visibility
                return mCount;
            }
        }
    }

    private static final int INCREMENTS = 1_000_000;

    public static void main(String[] args) throws InterruptedException {
        UnsafeCounter unsafe = new UnsafeCounter();
        runTwoThreads(unsafe::increment);
        System.out.println("unsafe counter: " + unsafe.get() + " (expected " + 2 * INCREMENTS + ")");

        SafeCounter safe = new SafeCounter();
        runTwoThreads(safe::increment);
        System.out.println("safe counter:   " + safe.get() + " (expected " + 2 * INCREMENTS + ")");
    }

    static void runTwoThreads(Runnable increment) throws InterruptedException {
        Runnable loop = () -> {
            for (int i = 0; i < INCREMENTS; i++) {
                increment.run();
            }
        };
        Thread a = new Thread(loop, "a");
        Thread b = new Thread(loop, "b");
        a.start();
        b.start();
        a.join();
        b.join();
    }
}
