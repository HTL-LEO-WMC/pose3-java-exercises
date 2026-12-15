package at.htlleonding.threads;

/** A bank account. Step 6 makes it thread-safe, step 9 adds a deadlock-free transferTo. */
public class Account {

    private final int mId;
    private int mBalance;

    public Account(int id, int initialBalance) {
        mId = id;
        mBalance = initialBalance;
    }

    public int getId() {
        return mId;
    }

    public int getBalance() {
        return mBalance;
    }

    public void deposit(int amount) {
        mBalance += amount;
    }

    public void withdraw(int amount) {
        mBalance -= amount;                 // overdraft allowed: keeps the simulation simple
    }
}
