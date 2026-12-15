package at.htlleonding.shop;

/** A product with its price in cents, so that no floating point money ever appears. */
public record Product(String name, int priceInCents) {

    public Product {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (priceInCents < 0) {
            throw new IllegalArgumentException("price must not be negative: " + priceInCents);
        }
    }
}
