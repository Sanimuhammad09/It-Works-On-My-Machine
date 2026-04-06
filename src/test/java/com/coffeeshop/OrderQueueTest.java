package com.coffeeshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderQueueTest {

    private static final String DRINK_LATTE = "Latte";
    private static final String DRINK_ESPRESSO = "Espresso";
    private static final int QTY_ONE = 1;
    private static final int QTY_TWO = 2;

    private OrderQueue queue;

    @BeforeEach
    void setUp() {
        queue = new OrderQueue();
    }

    @Test
    void enqueue_whenValid_increasesSize() {
        queue.enqueue(new Order(DRINK_LATTE, QTY_ONE));
        assertEquals(1, queue.size());
        assertFalse(queue.isEmpty());
    }

    @Test
    void enqueue_whenNull_throws() {
        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
    }

    @Test
    void peekNext_returnsHeadWithoutRemoving() {
        Order first = new Order(DRINK_LATTE, QTY_ONE);
        Order second = new Order(DRINK_ESPRESSO, QTY_TWO);
        queue.enqueue(first);
        queue.enqueue(second);

        assertSame(first, queue.peekNext());
        assertEquals(2, queue.size());
    }

    @Test
    void startProcessingNext_whenEmpty_returnsNull() {
        assertNull(queue.startProcessingNext());
    }

    @Test
    void startProcessingNext_setsProcessingAndRemovesFromQueue() {
        Order order = new Order(DRINK_LATTE, QTY_ONE);
        queue.enqueue(order);

        Order started = queue.startProcessingNext();

        assertSame(order, started);
        assertEquals(OrderStatus.PROCESSING, order.getStatus());
        assertTrue(queue.isEmpty());
    }

    @Test
    void complete_whenProcessing_marksCompleted() {
        Order order = new Order(DRINK_LATTE, QTY_ONE);
        queue.enqueue(order);
        queue.startProcessingNext();

        assertTrue(queue.complete(order));
        assertEquals(OrderStatus.COMPLETED, order.getStatus());
    }

    @Test
    void complete_whenNotProcessing_returnsFalse() {
        Order pending = new Order(DRINK_LATTE, QTY_ONE);
        assertFalse(queue.complete(pending));
        assertEquals(OrderStatus.PENDING, pending.getStatus());
    }

    @Test
    void complete_whenNull_throws() {
        assertThrows(NullPointerException.class, () -> queue.complete(null));
    }
}
