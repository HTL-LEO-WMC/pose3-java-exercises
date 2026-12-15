package at.htlleonding.shop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@Tag("fast")
@DisplayName("Cart")
class CartTest {

    private final Product mCoffee = new Product("Coffee", 350);
    private final Product mCake = new Product("Cake", 420);
    private Cart mCart;

    @BeforeEach
    void createCart() {
        mCart = new Cart();
    }

    @Test
    void newCartIsEmpty() {
        assertTrue(mCart.isEmpty());
        assertEquals(0, mCart.totalInCents());
    }

    @Test
    void addingAProductCountsIt() {
        mCart.add(mCoffee);                                   // act

        assertAll("one coffee",                               // every check runs, all failures reported
            () -> assertFalse(mCart.isEmpty()),
            () -> assertEquals(1, mCart.itemCount()),
            () -> assertEquals(350, mCart.totalInCents()));
    }

    @Test
    void addingTwiceSumsTheQuantity() {
        mCart.add(mCoffee, 2);
        mCart.add(mCoffee);

        assertEquals(3, mCart.quantityOf(mCoffee));
    }

    @Test
    @DisplayName("2 coffees and 1 cake cost 11,20 EUR")
    void totalsSeveralLines() {
        mCart.add(mCoffee, 2);
        mCart.add(mCake);

        assertEquals(1120, mCart.totalInCents());
        assertEquals("11,20 EUR", Money.format(mCart.totalInCents()));
    }

    @Test
    void removeReportsWhetherTheProductWasThere() {
        mCart.add(mCoffee);

        assertTrue(mCart.remove(mCoffee));
        assertFalse(mCart.remove(mCoffee));
        assertTrue(mCart.isEmpty());
    }

    @Test
    void voucherReducesTheTotal() {
        mCart.add(mCake);
        mCart.applyVoucher(Voucher.TEN_PERCENT);

        assertEquals(378, mCart.totalInCents());
    }

    @Test
    void checkoutOfEmptyCartThrows() {
        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> mCart.checkout());

        assertEquals("cannot check out an empty cart", ex.getMessage());
    }

    @Test
    void checkoutEmptiesTheCartAndKeepsTheReceipt() {
        mCart.add(mCoffee, 2);
        mCart.applyVoucher(Voucher.STUDENT);

        Receipt receipt = mCart.checkout();

        assertAll("receipt",
            () -> assertEquals(2, receipt.itemCount()),
            () -> assertEquals(595, receipt.totalInCents()),
            () -> assertEquals(Voucher.STUDENT, receipt.voucher()),
            () -> assertTrue(mCart.isEmpty()),
            () -> assertEquals(Voucher.NONE, mCart.voucher()));
    }

    @Test
    @Disabled("issue #7: negative quantities should remove items, not decided yet")
    void negativeQuantityRemovesItems() {
        mCart.add(mCoffee, -1);
    }

    @Test
    void fileSeparatorOnLinux() {
        assumeTrue(System.getProperty("os.name").toLowerCase().contains("linux"), "Linux only");

        assertEquals("/", System.getProperty("file.separator"));
    }
}
