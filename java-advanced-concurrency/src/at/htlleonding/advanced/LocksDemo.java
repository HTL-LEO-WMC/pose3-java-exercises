package at.htlleonding.advanced;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/** Step: tryLock with a timeout breaks hold-and-wait. Two transfers in opposite order, no deadlock. */
public class LocksDemo {

    static class Account {
        final ReentrantLock mLock = new ReentrantLock();
        int mBalance;

        Account(int balance) { mBalance = balance; }
    }

    static int sSkipped = 0;

    static boolean transfer(Account from, Account to, int amount) throws InterruptedException {
        if (!from.mLock.tryLock(50, TimeUnit.MILLISECONDS)) {
            return false;                                      // busy, give up
        }
        try {
            Watchdog.sleepQuietly(1);                          // invite the deadlock
            if (!to.mLock.tryLock(50, TimeUnit.MILLISECONDS)) {
                return false;                                  // holding one lock, could not get the other: back off
            }
            try {
                from.mBalance -= amount;
                to.mBalance += amount;
                return true;
            } finally {
                to.mLock.unlock();
            }
        } finally {
            from.mLock.unlock();                               // ALWAYS in finally
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account a = new Account(1000);
        Account b = new Account(1000);
        Runnable aToB = () -> {
            try {
                for (int i = 0; i < 200; i++) {
                    while (!transfer(a, b, 1)) { sSkipped++; }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        Runnable bToA = () -> {
            try {
                for (int i = 0; i < 200; i++) {
                    while (!transfer(b, a, 1)) { sSkipped++; }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        Thread t1 = new Thread(aToB, "a-to-b");
        Thread t2 = new Thread(bToA, "b-to-a");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("balances " + a.mBalance + " and " + b.mBalance + ", attempts that backed off: " + sSkipped);
    }
}
