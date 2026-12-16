package at.htlleonding.advanced;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/** Step: tryLock with a timeout breaks hold-and-wait. Two transfers in opposite order, no deadlock. */
public class LocksDemo {

    static class Account {
        final ReentrantLock mLock = new ReentrantLock();
        int mBalance;                                          // guarded by mLock

        Account(int balance) { mBalance = balance; }
    }

    static final AtomicInteger sBackedOff = new AtomicInteger();

    /** Takes both locks, but gives up after 50 ms instead of waiting forever. */
    static boolean tryTransfer(Account from, Account to, int amount) throws InterruptedException {
        if (!from.mLock.tryLock(50, TimeUnit.MILLISECONDS)) {
            return false;                                      // busy, give up
        }
        try {
            Watchdog.sleepQuietly(1);                          // invite the deadlock
            if (!to.mLock.tryLock(50, TimeUnit.MILLISECONDS)) {
                return false;                                  // holding one, cannot get the other: back off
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

    static Thread transferMany(Account from, Account to, String name) {
        return Thread.ofPlatform().name(name).start(() -> {
            try {
                for (int i = 0; i < 200; i++) {
                    while (!tryTransfer(from, to, 1)) {
                        sBackedOff.incrementAndGet();          // both locks released ...
                        Thread.sleep(ThreadLocalRandom.current().nextInt(1, 10));   // ... wait a random time: no livelock
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    public static void main(String[] args) throws InterruptedException {
        Account a = new Account(1000);
        Account b = new Account(1000);
        Thread t1 = transferMany(a, b, "a-to-b");
        Thread t2 = transferMany(b, a, "b-to-a");
        t1.join();
        t2.join();
        System.out.println("balances " + a.mBalance + " and " + b.mBalance + ", attempts that backed off: " + sBackedOff.get());
    }
}
