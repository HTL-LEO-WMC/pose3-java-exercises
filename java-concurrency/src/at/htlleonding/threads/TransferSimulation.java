package at.htlleonding.threads;

import java.util.Random;

/**
 * Step 6: many threads move money between accounts. The total must never change.
 * Run with "unsafe" to see money vanish, without an argument to see the synchronized version hold.
 */
public class TransferSimulation {

    private static final int ACCOUNTS = 10;
    private static final int START_BALANCE = 10_000;
    private static final int THREADS = 8;
    private static final int TRANSFERS_PER_THREAD = 200_000;

    public static void main(String[] args) throws InterruptedException {
        boolean unsafe = args.length > 0 && args[0].equals("unsafe");
        System.out.println(unsafe ? "UnsafeAccount, no synchronization" : "Account, synchronized");

        Account[] safe = new Account[ACCOUNTS];
        UnsafeAccount[] risky = new UnsafeAccount[ACCOUNTS];
        for (int i = 0; i < ACCOUNTS; i++) {
            safe[i] = new Account(i, START_BALANCE);
            risky[i] = new UnsafeAccount(i, START_BALANCE);
        }

        Thread[] workers = new Thread[THREADS];
        for (int t = 0; t < THREADS; t++) {
            workers[t] = new Thread(() -> {
                Random random = new Random();
                for (int i = 0; i < TRANSFERS_PER_THREAD; i++) {
                    int from = random.nextInt(ACCOUNTS);
                    int to = random.nextInt(ACCOUNTS);
                    int amount = random.nextInt(50);
                    if (unsafe) {
                        risky[from].withdraw(amount);
                        risky[to].deposit(amount);
                    } else {
                        safe[from].withdraw(amount);
                        safe[to].deposit(amount);
                    }
                }
            }, "teller-" + t);
            workers[t].start();
        }
        for (Thread w : workers) {
            w.join();
        }

        long total = 0;
        for (int i = 0; i < ACCOUNTS; i++) {
            total += unsafe ? risky[i].getBalance() : safe[i].getBalance();
        }
        System.out.println("total money: " + total + " (expected " + (long) ACCOUNTS * START_BALANCE + ")");
    }
}
