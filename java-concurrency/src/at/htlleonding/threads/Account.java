package at.htlleonding.threads;

/** A bank account. Step 6 adds synchronized, step 9 adds the lock ordering in transferTo. */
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

    public synchronized int getBalance() {
        return mBalance;
    }

    public synchronized void deposit(int amount) {
        mBalance += amount;
    }

    public synchronized void withdraw(int amount) {
        mBalance -= amount;                 // overdraft allowed: keeps the simulation simple
    }

    /** Transfers with both locks held, always in id order, so two transfers can never deadlock. */
    public void transferTo(Account other, int amount) {
        Account first = mId < other.mId ? this : other;
        Account second = first == this ? other : this;
        synchronized (first) {
            synchronized (second) {
                withdraw(amount);
                other.deposit(amount);
            }
        }
    }
}
