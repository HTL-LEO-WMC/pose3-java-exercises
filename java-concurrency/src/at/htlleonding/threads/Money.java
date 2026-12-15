package at.htlleonding.threads;

/** Step 11: an immutable value. Any number of threads may read it, nothing to protect. */
public record Money(long cents, String currency) {

    public Money {
        if (cents < 0) {
            throw new IllegalArgumentException("negative amount");
        }
    }

    public Money plus(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("currency mismatch");
        }
        return new Money(cents + other.cents, currency);    // a NEW object, the old one is untouched
    }

    public static void main(String[] args) throws InterruptedException {
        Money price = new Money(1999, "EUR");
        Thread[] readers = new Thread[4];
        for (int i = 0; i < readers.length; i++) {
            readers[i] = new Thread(() -> {
                Money total = price.plus(price);            // each thread builds its own result
                System.out.println(Thread.currentThread().getName() + " sees " + total);
            }, "reader-" + i);
            readers[i].start();
        }
        for (Thread r : readers) {
            r.join();
        }
        System.out.println("price is still " + price);
    }
}
