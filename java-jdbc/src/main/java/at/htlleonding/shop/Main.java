package at.htlleonding.shop;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/** Step 9: the repository in use. No java.sql import in this file. */
public class Main {

    public static void main(String[] args) throws SQLException {
        ProductRepository repository = new ProductRepository(Database.dataSource());

        int id = repository.insert(new Product(0, "Monitor", 1, 329.00, 5, LocalDate.of(2026, 9, 23)));
        System.out.println("inserted Monitor with id " + id);

        Product monitor = repository.findById(id).orElseThrow();
        repository.update(new Product(monitor.id(), monitor.name(), monitor.categoryId(), 299.00, 4, monitor.addedOn()));
        System.out.println("updated:  " + repository.findById(id).orElseThrow());

        System.out.println("missing:  " + repository.findById(9_999));

        List<Product> all = repository.findAll();
        System.out.println("--- all " + all.size() + " products");
        all.forEach(System.out::println);

        System.out.println("deleted:  " + repository.deleteById(id));
        System.out.println("left:     " + repository.findAll().size());
    }
}
