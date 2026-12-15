package at.htlleonding.shop;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Step1Schema {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {

            DatabaseMetaData meta = conn.getMetaData();
            System.out.println("connected to " + meta.getDatabaseProductName()
                    + " " + meta.getDatabaseProductVersion()
                    + " via " + meta.getDriverName() + " " + meta.getDriverVersion());

            stmt.executeUpdate("DROP TABLE IF EXISTS users");
            stmt.executeUpdate("DROP TABLE IF EXISTS products");
            stmt.executeUpdate("DROP TABLE IF EXISTS categories");

            int rows = stmt.executeUpdate("""
                    CREATE TABLE categories (
                        id          INTEGER PRIMARY KEY,
                        name        VARCHAR(40)  NOT NULL,
                        description VARCHAR(255)
                    )""");
            System.out.println("categories created, executeUpdate returned " + rows);

            stmt.executeUpdate("""
                    CREATE TABLE products (
                        id          INTEGER PRIMARY KEY,
                        name        VARCHAR(60)  NOT NULL UNIQUE,
                        categoryId  INTEGER,
                        unitPrice   REAL,
                        CONSTRAINT FK_products_category
                            FOREIGN KEY (categoryId) REFERENCES categories(id)
                    )""");
            stmt.executeUpdate("ALTER TABLE products ADD COLUMN stock INTEGER");
            stmt.executeUpdate("ALTER TABLE products ADD COLUMN addedOn DATE");
            System.out.println("products created and altered");

            stmt.executeUpdate("""
                    CREATE TABLE users (
                        id       INTEGER PRIMARY KEY,
                        username VARCHAR(40) NOT NULL UNIQUE,
                        password VARCHAR(40) NOT NULL
                    )""");
            System.out.println("users created");
        }
    }
}
