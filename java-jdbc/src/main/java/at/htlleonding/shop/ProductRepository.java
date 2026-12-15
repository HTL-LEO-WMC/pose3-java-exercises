package at.htlleonding.shop;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** One class per table. The rest of the program never sees java.sql. */
public class ProductRepository {

    private static final String COLUMNS = "id, name, categoryId, unitPrice, stock, addedOn";

    private final DataSource mDataSource;

    public ProductRepository(DataSource dataSource) {
        mDataSource = dataSource;
    }

    public List<Product> findAll() throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM products ORDER BY name";
        List<Product> result = new ArrayList<>();
        try (Connection conn = mDataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(toProduct(rs));
            }
        }
        return result;
    }

    public Optional<Product> findById(int id) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM products WHERE id = ?";
        try (Connection conn = mDataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(toProduct(rs)) : Optional.empty();
            }
        }
    }

    /** Inserts and returns the generated id. */
    public int insert(Product product) throws SQLException {
        String sql = "INSERT INTO products (name, categoryId, unitPrice, stock, addedOn) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = mDataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, product.name());
            stmt.setObject(2, product.categoryId(), Types.INTEGER);     // null-safe
            stmt.setDouble(3, product.unitPrice());
            stmt.setObject(4, product.stock(), Types.INTEGER);
            stmt.setObject(5, product.addedOn());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    public boolean update(Product product) throws SQLException {
        String sql = "UPDATE products SET name = ?, categoryId = ?, unitPrice = ?, stock = ?, addedOn = ? WHERE id = ?";
        try (Connection conn = mDataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, product.name());
            stmt.setObject(2, product.categoryId(), Types.INTEGER);
            stmt.setDouble(3, product.unitPrice());
            stmt.setObject(4, product.stock(), Types.INTEGER);
            stmt.setObject(5, product.addedOn());
            stmt.setInt(6, product.id());
            return stmt.executeUpdate() == 1;
        }
    }

    public boolean deleteById(int id) throws SQLException {
        try (Connection conn = mDataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM products WHERE id = ?")) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() == 1;
        }
    }

    private static Product toProduct(ResultSet rs) throws SQLException {
        int categoryId = rs.getInt("categoryId");
        Integer category = rs.wasNull() ? null : categoryId;
        int stock = rs.getInt("stock");
        Integer stockOrNull = rs.wasNull() ? null : stock;
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                category,
                rs.getDouble("unitPrice"),
                stockOrNull,
                rs.getObject("addedOn", LocalDate.class));
    }
}
