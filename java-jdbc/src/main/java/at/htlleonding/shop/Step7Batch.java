package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Step7Batch {

    private static final int ROWS = 2_000;

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM products WHERE name LIKE 'Item %'");

            long start = System.nanoTime();
            try (PreparedStatement insert = conn.prepareStatement(
                    "INSERT INTO products (name, unitPrice, stock) VALUES (?, ?, ?)")) {
                for (int i = 0; i < ROWS; i++) {                    // one round trip per row, auto-commit
                    insert.setString(1, "Item loop " + i);
                    insert.setDouble(2, i * 0.5);
                    insert.setInt(3, 1);
                    insert.executeUpdate();
                }
            }
            System.out.printf("loop:  %d rows in %d ms%n", ROWS, (System.nanoTime() - start) / 1_000_000);

            start = System.nanoTime();
            conn.setAutoCommit(false);
            try (PreparedStatement insert = conn.prepareStatement(
                    "INSERT INTO products (name, unitPrice, stock) VALUES (?, ?, ?)")) {
                for (int i = 0; i < ROWS; i++) {
                    insert.setString(1, "Item batch " + i);
                    insert.setDouble(2, i * 0.5);
                    insert.setInt(3, 1);
                    insert.addBatch();                              // queue this parameter set
                }
                int[] counts = insert.executeBatch();               // one round trip
                conn.commit();
                System.out.printf("batch: %d rows in %d ms%n", counts.length, (System.nanoTime() - start) / 1_000_000);
            } finally {
                conn.setAutoCommit(true);
            }

            stmt.executeUpdate("DELETE FROM products WHERE name LIKE 'Item %'");
        }
    }
}
