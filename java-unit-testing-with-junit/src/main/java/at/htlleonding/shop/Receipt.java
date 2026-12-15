package at.htlleonding.shop;

import java.util.List;

/** What checkout returns: the lines that were bought and what was paid. */
public record Receipt(List<Line> lines, int totalInCents, Voucher voucher) {

    public record Line(Product product, int quantity) {

        public int lineTotalInCents() {
            return product.priceInCents() * quantity;
        }
    }

    public int itemCount() {
        return lines.stream().mapToInt(Line::quantity).sum();
    }
}
