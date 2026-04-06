package com.coffeeshop;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

/**
 * FIFO queue for coffee orders. Processing moves an order to {@link OrderStatus#PROCESSING}
 * then {@link OrderStatus#COMPLETED}.
 */
public class OrderQueue {

    private final Queue<Order> queue = new ArrayDeque<>();

    public void enqueue(Order order) {
        queue.add(Objects.requireNonNull(order, "order"));
    }

    public Order peekNext() {
        return queue.peek();
    }

    /**
     * Removes the next order from the queue and marks it {@link OrderStatus#PROCESSING}.
     *
     * @return the order being processed, or {@code null} if the queue is empty
     */
    public Order startProcessingNext() {
        Order next = queue.poll();
        if (next != null) {
            next.setStatus(OrderStatus.PROCESSING);
        }
        return next;
    }

    /**
     * Completes the given order if it is currently {@link OrderStatus#PROCESSING}.
     *
     * @return {@code true} if the order was completed
     */
    public boolean complete(Order order) {
        Objects.requireNonNull(order, "order");
        if (order.getStatus() != OrderStatus.PROCESSING) {
            return false;
        }
        order.setStatus(OrderStatus.COMPLETED);
        return true;
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
