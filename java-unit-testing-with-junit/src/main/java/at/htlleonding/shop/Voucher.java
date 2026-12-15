package at.htlleonding.shop;

/** Discount vouchers. Each constant knows its percentage and can apply it to an amount. */
public enum Voucher {
    NONE(0),
    TEN_PERCENT(10),
    STUDENT(15),
    TWENTY_PERCENT(20);

    private final int mDiscountPercent;

    Voucher(int discountPercent) {
        mDiscountPercent = discountPercent;
    }

    public int discountPercent() {
        return mDiscountPercent;
    }

    /** Returns the amount after the discount, rounded down to whole cents. */
    public int apply(int amountInCents) {
        return amountInCents - amountInCents * mDiscountPercent / 100;
    }
}
