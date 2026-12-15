package at.htlleonding.shop;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Tag("fast")
class ProductTest {

    @ParameterizedTest
    @NullAndEmptySource                     // null and ""
    @ValueSource(strings = {" ", "\t", "  \n"})   // plus these: five runs in total
    void blankNamesAreRejected(String name) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Product(name, 100));

        assertEquals("name must not be blank", ex.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -100, Integer.MIN_VALUE})
    void negativePricesAreRejected(int price) {
        assertThrows(IllegalArgumentException.class, () -> new Product("Coffee", price));
    }
}
