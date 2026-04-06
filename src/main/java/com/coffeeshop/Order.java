package com.coffeeshop;

import java.util.Objects;
import java.util.UUID;

public final class Order {

    private final String id;
    private final String drinkName;
    private final int quantity;
    private OrderStatus status;

    public Order(String drinkName, int quantity) {
        this(UUID.randomUUID().toString(), drinkName, quantity, OrderStatus.PENDING);
    }

    public Order(String id, String drinkName, int quantity, OrderStatus status) {
        this.id = Objects.requireNonNull(id, "id");
        this.drinkName = Objects.requireNonNull(drinkName, "drinkName");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.quantity = quantity;
        this.status = Objects.requireNonNull(status, "status");
    }

    public String getId() {
        return id;
    }

    public String getDrinkName() {
        return drinkName;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = Objects.requireNonNull(status, "status");
    }
}
