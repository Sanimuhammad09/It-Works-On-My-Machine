package com.coffeeshop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;
import java.util.Optional;

/**
 * JDBC helper for persisting orders. The JDBC URL is injected so tests can use an in-memory database.
 */
public class DatabaseUtil implements AutoCloseable {

    private final String jdbcUrl;
    private Connection connection;

    public DatabaseUtil(String jdbcUrl) {
        this.jdbcUrl = Objects.requireNonNull(jdbcUrl, "jdbcUrl");
    }

    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(jdbcUrl);
        }
        return connection;
    }

    public void initSchema() throws SQLException {
        try (Statement st = getConnection().createStatement()) {
            st.execute(
                    """
                    CREATE TABLE IF NOT EXISTS orders (
                        id VARCHAR(64) PRIMARY KEY,
                        drink_name VARCHAR(255) NOT NULL,
                        quantity INT NOT NULL,
                        status VARCHAR(32) NOT NULL
                    )
                    """
            );
        }
    }

    public void saveOrder(Order order) throws SQLException {
        Objects.requireNonNull(order, "order");
        String sql = "MERGE INTO orders (id, drink_name, quantity, status) KEY (id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, order.getId());
            ps.setString(2, order.getDrinkName());
            ps.setInt(3, order.getQuantity());
            ps.setString(4, order.getStatus().name());
            ps.executeUpdate();
        }
    }

    public Optional<Order> findOrderById(String id) throws SQLException {
        Objects.requireNonNull(id, "id");
        String sql = "SELECT id, drink_name, quantity, status FROM orders WHERE id = ?";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                return Optional.of(
                        new Order(
                                rs.getString("id"),
                                rs.getString("drink_name"),
                                rs.getInt("quantity"),
                                OrderStatus.valueOf(rs.getString("status"))
                        )
                );
            }
        }
    }

    @Override
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
