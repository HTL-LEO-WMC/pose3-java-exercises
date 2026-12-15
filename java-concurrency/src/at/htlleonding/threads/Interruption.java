package at.htlleonding.threads;

/** Step 3: stopping a thread the only legal way, by asking it. */
public class Interruption {

    static class Worker implements Runnable {
        private int mSteps = 0;

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {   // 1: check the flag
                mSteps++;
                try {
                    Thread.sleep(100);                          // 2: blocking call
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();         // 3: restore the flag
                    break;                                      // 4: and leave
                }
            }
            System.out.println("worker stopped cleanly after " + mSteps + " steps");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(new Worker(), "worker");
        t.start();
        Thread.sleep(1000);
        System.out.println("main: asking the worker to stop");
        t.interrupt();                                          // 5: the request
        t.join();
        System.out.println("main: worker is " + t.getState());
    }
}
