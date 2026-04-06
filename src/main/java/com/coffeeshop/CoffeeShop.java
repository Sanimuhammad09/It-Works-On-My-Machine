package com.coffeeshop;

import java.util.Objects;

/**
 * Singleton facade for the demo coffee shop (order queue + chat).
 */
public final class CoffeeShop {

    private static volatile CoffeeShop instance;

    private final String name;
    private final OrderQueue orderQueue;
    private final ChatService chatService;

    private CoffeeShop(String name) {
        this.name = Objects.requireNonNull(name, "name");
        this.orderQueue = new OrderQueue();
        this.chatService = new ChatService();
    }

    public static CoffeeShop getInstance() {
        return getInstance("Downtown Coffee");
    }

    public static CoffeeShop getInstance(String shopName) {
        if (instance == null) {
            synchronized (CoffeeShop.class) {
                if (instance == null) {
                    instance = new CoffeeShop(shopName);
                }
            }
        }
        return instance;
    }

    /**
     * Resets the singleton for isolated tests. Not for production use.
     */
    public static void resetForTesting() {
        synchronized (CoffeeShop.class) {
            instance = null;
        }
    }

    public String getName() {
        return name;
    }

    public OrderQueue getOrderQueue() {
        return orderQueue;
    }

    public ChatService getChatService() {
        return chatService;
    }
}
