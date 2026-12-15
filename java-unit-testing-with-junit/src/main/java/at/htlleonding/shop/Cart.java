package at.htlleonding.shop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** A shopping cart: products with quantities, one voucher, a total, and a checkout. */
public class Cart {

    private final Map<Product, Integer> mQuantities = new LinkedHashMap<>();
    private Voucher mVoucher = Voucher.NONE;

    public void add(Product product) {
        add(product, 1);
    }

    public void add(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive: " + quantity);
        }
        mQuantities.merge(product, quantity, Integer::sum);
    }

    /** Removes the product completely, whatever its quantity. Returns false if it was not in the cart. */
    public boolean remove(Product product) {
        return mQuantities.remove(product) != null;
    }

    public void applyVoucher(Voucher voucher) {
        if (voucher == null) {
            throw new IllegalArgumentException("voucher must not be null");
        }
        mVoucher = voucher;
    }

    public Voucher voucher() {
        return mVoucher;
    }

    public boolean isEmpty() {
        return mQuantities.isEmpty();
    }

    public int itemCount() {
        return mQuantities.values().stream().mapToInt(Integer::intValue).sum();
    }

    public int quantityOf(Product product) {
        return mQuantities.getOrDefault(product, 0);
    }

    /** The sum of all lines, before the voucher. */
    public int subtotalInCents() {
        int sum = 0;
        for (Map.Entry<Product, Integer> entry : mQuantities.entrySet()) {
            sum += entry.getKey().priceInCents() * entry.getValue();
        }
        return sum;
    }

    /** The subtotal after the voucher. */
    public int totalInCents() {
        return mVoucher.apply(subtotalInCents());
    }

    /** Produces the receipt and empties the cart. An empty cart cannot check out. */
    public Receipt checkout() {
        if (isEmpty()) {
            throw new IllegalStateException("cannot check out an empty cart");
        }
        List<Receipt.Line> lines = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : mQuantities.entrySet()) {
            lines.add(new Receipt.Line(entry.getKey(), entry.getValue()));
        }
        Receipt receipt = new Receipt(List.copyOf(lines), totalInCents(), mVoucher);
        mQuantities.clear();
        mVoucher = Voucher.NONE;
        return receipt;
    }
}
