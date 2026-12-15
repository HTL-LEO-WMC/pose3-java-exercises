package at.htlleonding.threads;

/** The same account without any synchronization. Money disappears or appears under load. */
public class UnsafeAccount {

    private final int mId;
    private int mBalance;

    public UnsafeAccount(int id, int initialBalance) {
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
        mBalance -= amount;                 // no check: keeps the demo free of exceptions
    }
}
