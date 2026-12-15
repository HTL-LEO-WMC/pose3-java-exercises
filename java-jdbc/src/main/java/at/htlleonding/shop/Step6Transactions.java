package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Step6Transactions {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect()) {
            printStock(conn, "before");

            System.out.println("--- move 3 Laptops to the Keyboard shelf: both updates or neither");
            moveStock(conn, 1, 3, 3);
            printStock(conn, "after a successful transfer");

            System.out.println("--- move 100 Laptops: the check fails, the first update is rolled back");
            try {
                moveStock(conn, 1, 3, 100);
            } catch (SQLException e) {
                System.out.println("rolled back: " + e.getMessage());
            }
            printStock(conn, "after the failed transfer");
        }
    }

    static void moveStock(Connection conn, int fromId, int toId, int amount) throws SQLException {
        conn.setAutoCommit(false);                                   // start a unit of work
        try (PreparedStatement take = conn.prepareStatement(
                     "UPDATE products SET stock = stock - ? WHERE id = ?");
             PreparedStatement give = conn.prepareStatement(
                     "UPDATE products SET stock = stock + ? WHERE id = ?");
             PreparedStatement check = conn.prepareStatement(
                     "SELECT stock FROM products WHERE id = ?")) {
            take.setInt(1, amount);
            take.setInt(2, fromId);
            take.executeUpdate();                                    // first change, not yet visible to others

            check.setInt(1, fromId);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next() && rs.getInt("stock") < 0) {
                    throw new SQLException("stock of product " + fromId + " would become negative");
                }
            }

            give.setInt(1, amount);
            give.setInt(2, toId);
            give.executeUpdate();
            conn.commit();                                           // both, or ...
        } catch (SQLException e) {
            conn.rollback();                                         // ... neither
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    static void printStock(Connection conn, String when) throws SQLException {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name, stock FROM products WHERE id IN (1, 3) ORDER BY id")) {
            StringBuilder line = new StringBuilder(when + ": ");
            while (rs.next()) {
                line.append(rs.getString("name")).append('=').append(rs.getInt("stock")).append("  ");
            }
            System.out.println(line);
        }
    }
}
