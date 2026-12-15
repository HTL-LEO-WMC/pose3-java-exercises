package at.htlleonding.shop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("fast")
@DisplayName("A cart")
class CartNestedTest {

    private Cart mCart;

    @BeforeEach
    void createCart() {
        mCart = new Cart();
    }

    @Nested
    @DisplayName("when empty")
    class WhenEmpty {

        @Test
        void hasNoItems() {
            assertTrue(mCart.isEmpty());
            assertEquals(0, mCart.itemCount());
        }

        @Test
        void cannotCheckOut() {
            assertThrows(IllegalStateException.class, () -> mCart.checkout());
        }
    }

    @Nested
    @DisplayName("after adding a coffee")
    class AfterAddingACoffee {

        private final Product mCoffee = new Product("Coffee", 350);

        @BeforeEach
        void addCoffee() {                          // the outer @BeforeEach ran first
            mCart.add(mCoffee);
        }

        @Test
        void isNotEmpty() {
            assertFalse(mCart.isEmpty());
        }

        @Test
        void checksOutOneItem() {
            assertEquals(1, mCart.checkout().itemCount());
        }
    }

    @RepeatedTest(5)
    void totalDoesNotDependOnInsertionOrder() {
        List<Product> products = new ArrayList<>(List.of(
                new Product("A", 100), new Product("B", 250), new Product("C", 999)));
        Collections.shuffle(products);              // a different order each repetition
        products.forEach(mCart::add);

        assertEquals(1349, mCart.totalInCents());
    }

    @Test
    @Timeout(value = 200, unit = TimeUnit.MILLISECONDS)
    void totalsTenThousandProductsQuickly() {
        for (int i = 0; i < 10_000; i++) {
            mCart.add(new Product("P" + i, i));
        }

        assertEquals(49_995_000, mCart.totalInCents());
    }
}
