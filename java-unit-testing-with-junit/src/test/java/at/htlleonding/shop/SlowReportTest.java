package at.htlleonding.shop;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Stands in for a slow test, a database or a network. Excluded with -DexcludedGroups=slow. */
@Tag("slow")
class SlowReportTest {

    @Test
    void formatsAMillionPrices() throws InterruptedException {
        Thread.sleep(300);                           // pretend this takes time
        String last = "";
        for (int cents = 0; cents < 1_000_000; cents++) {
            last = Money.format(cents);
        }

        assertEquals("9999,99 EUR", last);
    }
}
