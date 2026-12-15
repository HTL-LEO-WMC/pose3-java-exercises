package at.htlleonding.patterns.spotting;

import java.util.Locale;

// One concrete receipt: the hooks filled in, the skeleton untouched
public class PlainReceipt extends Receipt {

    @Override
    protected String header() {
        return String.format("%s%n", "Kaffeehaus Leonding");
    }

    @Override
    protected String footer(double total) {
        return String.format(Locale.ROOT, "%-20s %5.2f%n", "total", total);
    }
}
