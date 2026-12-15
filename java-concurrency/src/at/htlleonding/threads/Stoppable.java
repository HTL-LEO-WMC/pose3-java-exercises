package at.htlleonding.threads;

/** Step 5: visibility. A flag written by one thread and read by another must be volatile. */
public class Stoppable {

    private volatile boolean mStopRequested = false;   // volatile: always read from memory
    private long mSteps = 0;

    public void requestStop() {                          // called by the main thread
        mStopRequested = true;
    }

    public void work() {                                 // runs on the worker thread
        while (!mStopRequested) {
            mSteps++;
        }
        System.out.println("stopped after " + mSteps + " steps");
    }

    public static void main(String[] args) throws InterruptedException {
        Stoppable s = new Stoppable();
        Thread worker = new Thread(s::work, "worker");
        worker.start();
        Thread.sleep(500);
        s.requestStop();
        worker.join(2000);
        System.out.println("worker is " + worker.getState());
    }
}
