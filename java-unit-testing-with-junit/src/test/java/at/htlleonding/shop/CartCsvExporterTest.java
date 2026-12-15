package at.htlleonding.shop;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("fast")
class CartCsvExporterTest {

    @Test
    void writesHeaderLinesAndTotal(@TempDir Path dir) throws IOException {   // a fresh folder, deleted afterwards
        Cart cart = new Cart();
        cart.add(new Product("Coffee", 350), 2);
        cart.add(new Product("Cake", 420));
        Receipt receipt = cart.checkout();
        Path target = dir.resolve("receipt.csv");

        new CartCsvExporter().export(receipt, target);

        assertTrue(Files.exists(target));
        List<String> lines = Files.readAllLines(target);
        assertEquals(List.of(
                "name;quantity;lineTotal",
                "Coffee;2;7,00 EUR",
                "Cake;1;4,20 EUR",
                "TOTAL;3;11,20 EUR"), lines);
    }
}
