package at.htlleonding.shop;

import java.time.LocalDate;

/** One row of the products table. Immutable, equals and toString for free. */
public record Product(int id, String name, Integer categoryId, double unitPrice, Integer stock, LocalDate addedOn) {
}
