package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantConfigTest {

    @Test
    void testSingletonInstance() {

        RestaurantConfig first = RestaurantConfig.getInstance();
        RestaurantConfig second = RestaurantConfig.getInstance();

        assertSame(first, second,
                "Both references should use the same configuration instance");
    }

    @Test
    void testRestaurantName() {

        assertEquals("Bronco Kitchen",
                RestaurantConfig.getInstance().getRestaurantName(),
                "The restaurant name should match the configuration");
    }

    @Test
    void testTaxRate() {

        assertEquals(0.095,
                RestaurantConfig.getInstance().getTaxRate(),
                0.0001,
                "The tax rate should be 9.5 percent");
    }
}