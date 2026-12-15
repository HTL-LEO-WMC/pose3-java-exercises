package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Step2Data {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {

            int inserted = 0;
            inserted += stmt.executeUpdate("INSERT INTO categories (id, name) VALUES (1, 'Electronics')");
            inserted += stmt.executeUpdate("INSERT INTO categories (id, name) VALUES (2, 'Accessories')");
            inserted += stmt.executeUpdate("INSERT INTO categories (id, name) VALUES (3, 'Furniture')");
            inserted += stmt.executeUpdate(
                    "INSERT INTO products (id, name, categoryId, unitPrice, stock) VALUES (1, 'Laptop', 1, 999.99, 10)");
            inserted += stmt.executeUpdate(
                    "INSERT INTO products (id, name, categoryId, unitPrice, stock) VALUES (2, 'Mouse', NULL, 19.90, 0)");
            inserted += stmt.executeUpdate(
                    "INSERT INTO products (id, name, categoryId, unitPrice, stock) VALUES (3, 'Keyboard', 2, 49.00, NULL)");
            System.out.println("inserted rows: " + inserted);

            int updated = stmt.executeUpdate("UPDATE products SET unitPrice = 899.99 WHERE id = 1");
            System.out.println("updated rows:  " + updated);

            System.out.println("--- all products, by name and by index");
            try (ResultSet rs = stmt.executeQuery("SELECT id, name, unitPrice, stock FROM products")) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString(2);              // by index, 1-based
                    double price = rs.getDouble("unitPrice");
                    int stock = rs.getInt("stock");
                    String stockText = rs.wasNull() ? "unknown" : String.valueOf(stock);
                    System.out.printf("%d %-9s %8.2f  stock %s%n", id, name, price, stockText);
                }
            }

            System.out.println("--- LEFT JOIN: every product, category or NULL");
            try (ResultSet rs = stmt.executeQuery("""
                    SELECT p.name AS product, c.name AS category
                    FROM products p LEFT JOIN categories c ON p.categoryId = c.id
                    ORDER BY p.id""")) {
                while (rs.next()) {
                    System.out.printf("%-9s %s%n", rs.getString("product"), rs.getString("category"));
                }
            }

            int deleted = stmt.executeUpdate("DELETE FROM products WHERE stock = 0");
            System.out.println("deleted rows:  " + deleted + " (the Mouse, stock 0)");
        }
    }
}
