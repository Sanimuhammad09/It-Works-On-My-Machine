package com.coffeeshop;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class CoffeeShopTest {

    @AfterEach
    void tearDown() {
        CoffeeShop.resetForTesting();
    }

    @Test
    void getInstance_returnsSameSingleton() {
        CoffeeShop first = CoffeeShop.getInstance("Main Street");
        CoffeeShop second = CoffeeShop.getInstance("Another Name");

        assertSame(first, second);
    }

    @Test
    void getInstance_initializesCoreComponents() {
        CoffeeShop coffeeShop = CoffeeShop.getInstance("Downtown");

        assertNotNull(coffeeShop.getOrderQueue());
        assertNotNull(coffeeShop.getChatService());
    }

    @Test
    void resetForTesting_createsFreshSingletonLifecycle() {
        CoffeeShop first = CoffeeShop.getInstance("Downtown");
        CoffeeShop.resetForTesting();
        CoffeeShop second = CoffeeShop.getInstance("Downtown");

        assertNotSame(first, second);
    }
}
