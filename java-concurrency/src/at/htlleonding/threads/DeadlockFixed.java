package at.htlleonding.threads;

/** Step 9, the fix: the Account class takes both locks in id order, so the same two transfers finish. */
public class DeadlockFixed {

    public static void main(String[] args) throws InterruptedException {
        Account a = new Account(1, 1000);
        Account b = new Account(2, 1000);

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) a.transferTo(b, 1);
        }, "transfer-a-to-b");
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) b.transferTo(a, 1);
        }, "transfer-b-to-a");

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("both transfers done: " + a.getBalance() + " and " + b.getBalance());
    }
}
