package at.htlleonding.threads;

/** Step 2: watching a thread walk through its states, plus a daemon thread. */
public class Lifecycle {

    private static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(300);                   // TIMED_WAITING
                synchronized (LOCK) {                // BLOCKED while main holds LOCK
                    System.out.println("sleeper got the lock");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "sleeper");

        System.out.println("after new:      " + sleeper.getState());   // NEW
        sleeper.start();
        System.out.println("after start:    " + sleeper.getState());   // RUNNABLE
        Thread.sleep(100);
        System.out.println("while sleeping: " + sleeper.getState());   // TIMED_WAITING

        synchronized (LOCK) {
            Thread.sleep(400);                       // sleeper wakes up and wants LOCK
            System.out.println("wants our lock: " + sleeper.getState());   // BLOCKED
        }

        Thread waiter = new Thread(() -> {
            try {
                sleeper.join();                      // WAITING for sleeper to end
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "waiter");
        waiter.start();
        Thread.sleep(50);
        System.out.println("waiter joins:   " + waiter.getState());     // WAITING or TERMINATED

        sleeper.join();
        waiter.join();
        System.out.println("after join:     " + sleeper.getState());    // TERMINATED

        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("daemon tick");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }, "housekeeping");
        daemon.setDaemon(true);                      // the JVM may exit while this runs
        daemon.start();
        Thread.sleep(500);
        System.out.println("main ends, the daemon dies with the JVM");
    }
}
