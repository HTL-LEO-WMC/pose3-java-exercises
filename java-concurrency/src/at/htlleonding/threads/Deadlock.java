package at.htlleonding.threads;

/**
 * Step 9: two transfers in opposite directions, locks taken in opposite order.
 * The Watchdog from the starter code reports the deadlock after two seconds.
 */
public class Deadlock {

    static class NaiveAccount {
        private final int mId;
        private int mBalance;

        NaiveAccount(int id, int balance) {
            mId = id;
            mBalance = balance;
        }

        synchronized void withdraw(int amount) { mBalance -= amount; }

        synchronized void deposit(int amount) { mBalance += amount; }

        void transferTo(NaiveAccount other, int amount) {
            synchronized (this) {                          // lock A
                Watchdog.sleepQuietly(100);                // give the other thread time to take B
                synchronized (other) {                     // then lock B: deadlock if other does the same
                    withdraw(amount);
                    other.deposit(amount);
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        NaiveAccount a = new NaiveAccount(1, 1000);
        NaiveAccount b = new NaiveAccount(2, 1000);

        Thread t1 = new Thread(() -> a.transferTo(b, 10), "transfer-a-to-b");
        Thread t2 = new Thread(() -> b.transferTo(a, 20), "transfer-b-to-a");

        Watchdog.start(2000);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("both transfers done: " + a.mBalance + " and " + b.mBalance);   // never printed
    }
}
