package at.htlleonding.shop;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Writes a receipt as CSV: one header line, one line per product, one total line. */
public class CartCsvExporter {

    public Path export(Receipt receipt, Path target) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("name;quantity;lineTotal");
        for (Receipt.Line line : receipt.lines()) {
            lines.add(line.product().name() + ";" + line.quantity() + ";" + Money.format(line.lineTotalInCents()));
        }
        lines.add("TOTAL;" + receipt.itemCount() + ";" + Money.format(receipt.totalInCents()));
        Files.write(target, lines, StandardCharsets.UTF_8);
        return target;
    }
}
