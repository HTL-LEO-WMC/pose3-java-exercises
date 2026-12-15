package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Step5Injection {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM users");
            stmt.executeUpdate("INSERT INTO users (username, password) VALUES ('admin', 's3cret')");
            stmt.executeUpdate("INSERT INTO users (username, password) VALUES ('ada', 'lovelace')");

            String attacker = "x' OR '1'='1' --";
            System.out.println("--- vulnerable: SQL built by concatenation");
            System.out.println("ada / lovelace   -> " + loginVulnerable(conn, "ada", "lovelace"));
            System.out.println("ada / wrong      -> " + loginVulnerable(conn, "ada", "wrong"));
            System.out.println("attacker / empty -> " + loginVulnerable(conn, attacker, ""));

            System.out.println("--- safe: PreparedStatement");
            System.out.println("ada / lovelace   -> " + loginSafe(conn, "ada", "lovelace"));
            System.out.println("ada / wrong      -> " + loginSafe(conn, "ada", "wrong"));
            System.out.println("attacker / empty -> " + loginSafe(conn, attacker, ""));
        }
    }

    /** NEVER do this. It is here so that you see the attack succeed once. */
    static String loginVulnerable(Connection conn, String user, String pass) throws SQLException {
        String sql = "SELECT username FROM users WHERE username = '" + user
                + "' AND password = '" + pass + "'";
        System.out.println("   sql: " + sql);
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? "logged in as " + rs.getString("username") : "rejected";
        }
    }

    static String loginSafe(Connection conn, String user, String pass) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT username FROM users WHERE username = ? AND password = ?")) {
            stmt.setString(1, user);                        // a value, never SQL
            stmt.setString(2, pass);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? "logged in as " + rs.getString("username") : "rejected";
            }
        }
    }
}
