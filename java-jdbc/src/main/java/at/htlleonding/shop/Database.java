package at.htlleonding.shop;

import org.sqlite.SQLiteDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** One place that knows the URL. Everything else asks for a connection. */
public final class Database {

    public static final String URL = "jdbc:sqlite:shop.db";

    private Database() {
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static DataSource dataSource() {
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl(URL);
        return dataSource;
    }
}
