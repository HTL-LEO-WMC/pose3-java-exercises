package at.htlleonding.shop;

/** Formats cents as a price string, independent of the machine's locale. */
public final class Money {

    private Money() {
    }

    public static String format(int cents) {
        if (cents < 0) {
            throw new IllegalArgumentException("negative amount: " + cents);
        }
        return String.format("%d,%02d EUR", cents / 100, cents % 100);
    }
}
