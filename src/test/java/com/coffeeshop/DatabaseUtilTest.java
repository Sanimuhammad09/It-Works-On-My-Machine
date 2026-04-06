package com.coffeeshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DatabaseUtilTest {

    private static final String JDBC_URL = "jdbc:h2:mem:coffee;DB_CLOSE_DELAY=-1";
    private static final String ORDER_ID = "order-1";

    private DatabaseUtil databaseUtil;

    @BeforeEach
    void setUp() throws SQLException {
        databaseUtil = new DatabaseUtil(JDBC_URL);
        databaseUtil.initSchema();
    }

    @AfterEach
    void tearDown() throws Exception {
        databaseUtil.close();
    }

    @Test
    void getConnection_reusesSameOpenConnection() throws SQLException {
        Connection first = databaseUtil.getConnection();
        Connection second = databaseUtil.getConnection();

        assertSame(first, second);
        assertFalse(first.isClosed());
    }

    @Test
    void saveOrder_andFindOrderById_roundTripsData() throws SQLException {
        Order order = new Order(ORDER_ID, "Cappuccino", 2, OrderStatus.PENDING);

        databaseUtil.saveOrder(order);
        Optional<Order> loaded = databaseUtil.findOrderById(ORDER_ID);

        assertTrue(loaded.isPresent());
        assertEquals(ORDER_ID, loaded.get().getId());
        assertEquals("Cappuccino", loaded.get().getDrinkName());
        assertEquals(2, loaded.get().getQuantity());
        assertEquals(OrderStatus.PENDING, loaded.get().getStatus());
    }

    @Test
    void findOrderById_whenMissing_returnsEmpty() throws SQLException {
        assertTrue(databaseUtil.findOrderById("missing-id").isEmpty());
    }

    @Test
    void saveOrder_whenNull_throws() {
        assertThrows(NullPointerException.class, () -> databaseUtil.saveOrder(null));
    }
}
