package at.htlleonding.shop;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("fast")
class VoucherTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 99, 100, 12_345})
    void noneChangesNothing(int amount) {
        assertEquals(amount, Voucher.NONE.apply(amount));
    }

    @ParameterizedTest(name = "{0} on {1} cents leaves {2}")
    @CsvSource({
        "TEN_PERCENT,    1000, 900",
        "STUDENT,        1000, 850",
        "TWENTY_PERCENT, 1000, 800",
        "TEN_PERCENT,    99,   90",          // 9.9 is rounded down to 9 cents off
        "STUDENT,        1,    1"            // 0.15 cents off is nothing
    })
    void discountsRoundDown(Voucher voucher, int amount, int expected) {
        assertEquals(expected, voucher.apply(amount));
    }

    @ParameterizedTest
    @EnumSource(Voucher.class)
    void neverIncreasesTheAmount(Voucher voucher) {
        assertTrue(voucher.apply(1000) <= 1000);
    }

    @ParameterizedTest
    @EnumSource(value = Voucher.class, names = {"TEN_PERCENT", "STUDENT", "TWENTY_PERCENT"})
    void realVouchersReduceTheAmount(Voucher voucher) {
        assertTrue(voucher.apply(1000) < 1000);
    }

    @ParameterizedTest
    @MethodSource("largeAmounts")
    void worksForLargeAmounts(int amount) {
        assertEquals(amount * 9 / 10, Voucher.TEN_PERCENT.apply(amount));
    }

    static Stream<Integer> largeAmounts() {
        return Stream.of(1_000_000, 10_000_000, 200_000_000);
    }
}
