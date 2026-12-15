package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;

public class Step4Prepared {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect()) {

            System.out.println("--- insert with parameters");
            try (PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO products (name, categoryId, unitPrice, stock, addedOn) VALUES (?, ?, ?, ?, ?)")) {
                stmt.setString(1, "Bike");
                stmt.setInt(2, 3);
                stmt.setDouble(3, 1090.00);
                stmt.setNull(4, Types.INTEGER);                 // an explicit NULL
                stmt.setObject(5, LocalDate.of(2026, 9, 23));   // java.time via setObject
                System.out.println("inserted " + stmt.executeUpdate() + " row");

                stmt.setString(1, "Desk");                      // the same statement, new values
                stmt.setInt(2, 3);
                stmt.setDouble(3, 249.50);
                stmt.setInt(4, 4);
                stmt.setObject(5, LocalDate.now());
                System.out.println("inserted " + stmt.executeUpdate() + " row");
            }

            System.out.println("--- query with a parameter");
            try (PreparedStatement stmt = conn.prepareStatement(
                    "SELECT id, name, unitPrice, addedOn FROM products WHERE unitPrice >= ? ORDER BY unitPrice")) {
                stmt.setDouble(1, 200.0);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        LocalDate addedOn = rs.getObject("addedOn", LocalDate.class);
                        System.out.printf("%d %-9s %8.2f  added %s%n",
                                rs.getInt("id"), rs.getString("name"), rs.getDouble("unitPrice"), addedOn);
                    }
                }
            }
        }
    }
}
