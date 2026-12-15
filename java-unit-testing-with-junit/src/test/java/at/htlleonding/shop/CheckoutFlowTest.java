package at.htlleonding.shop;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * A scenario: three steps that share ONE cart through a static field, so they only work in this order.
 * Run it with MethodOrderer.Random once to see it fall apart. Unit tests must not look like this;
 * an integration flow may, and then the class says so in its name.
 */
@Tag("flow")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CheckoutFlowTest {

    private static final Cart sCart = new Cart();          // shared state: the reason ordering is needed

    @Test
    @Order(1)
    void step1AddsItems() {
        sCart.add(new Product("Coffee", 350), 2);
        sCart.add(new Product("Cake", 420));

        assertEquals(3, sCart.itemCount());
    }

    @Test
    @Order(2)
    void step2AppliesVoucher() {
        sCart.applyVoucher(Voucher.TEN_PERCENT);

        assertEquals(1008, sCart.totalInCents());          // 1120 minus 10 percent
    }

    @Test
    @Order(3)
    void step3ChecksOut() {
        Receipt receipt = sCart.checkout();

        assertEquals(1008, receipt.totalInCents());
        assertTrue(sCart.isEmpty());
    }
}
