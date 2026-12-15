package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Step3Errors {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {

            System.out.println("--- 1: the same primary key twice");
            try {
                stmt.executeUpdate("INSERT INTO products (id, name) VALUES (1, 'Laptop again')");
            } catch (SQLException e) {
                report(e);
            }

            System.out.println("--- 2: a typo in the SQL");
            try {
                stmt.executeUpdate("INSRET INTO products (id, name) VALUES (9, 'Typo')");
            } catch (SQLException e) {
                report(e);
            }

            System.out.println("--- 3: a query on a missing column");
            try {
                stmt.executeQuery("SELECT colour FROM products");
            } catch (SQLException e) {
                report(e);
            }
        }
    }

    static void report(SQLException e) {
        System.out.println("Message:   " + e.getMessage());
        System.out.println("SQLState:  " + e.getSQLState());
        System.out.println("ErrorCode: " + e.getErrorCode());
        System.out.println("Class:     " + e.getClass().getSimpleName());
    }
}
