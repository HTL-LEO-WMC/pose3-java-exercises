package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Step8Metadata {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect()) {
            DatabaseMetaData meta = conn.getMetaData();
            System.out.println("product:  " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            System.out.println("driver:   " + meta.getDriverName() + " " + meta.getDriverVersion());
            System.out.println("jdbc:     " + meta.getJDBCMajorVersion() + "." + meta.getJDBCMinorVersion());
            System.out.println("url:      " + meta.getURL());

            System.out.println("--- tables");
            try (ResultSet tables = meta.getTables(null, null, "%", new String[] {"TABLE"})) {
                while (tables.next()) {
                    System.out.println(tables.getString("TABLE_NAME"));
                }
            }

            System.out.println("--- columns of products, from the result set");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM products LIMIT 1")) {
                ResultSetMetaData rsMeta = rs.getMetaData();
                for (int i = 1; i <= rsMeta.getColumnCount(); i++) {
                    System.out.printf("%d %-11s %s%n", i, rsMeta.getColumnName(i), rsMeta.getColumnTypeName(i));
                }
            }

            System.out.println("--- foreign keys of products");
            try (ResultSet keys = meta.getImportedKeys(null, null, "products")) {
                while (keys.next()) {
                    System.out.println(keys.getString("FKCOLUMN_NAME") + " -> "
                            + keys.getString("PKTABLE_NAME") + "." + keys.getString("PKCOLUMN_NAME"));
                }
            }
        }
    }
}
