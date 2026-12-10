package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemDecoratorTest {

    @Test
    void testCheeseDecorator() {

        MenuItem item = new CheeseDecorator(new Burger());

        assertEquals("Burger + Cheese", item.getName());
        assertEquals(11.49, item.getPrice(), 0.001);
    }

    @Test
    void testBaconDecorator() {

        MenuItem item = new BaconDecorator(new Burger());

        assertEquals("Burger + Bacon", item.getName());
        assertEquals(11.99, item.getPrice(), 0.001);
    }

    @Test
    void testAvocadoDecorator() {

        MenuItem item = new AvocadoDecorator(new Salad());

        assertEquals("Salad + Avocado", item.getName());
        assertEquals(10.49, item.getPrice(), 0.001);
    }

    @Test
    void testMultipleDecorators() {

        MenuItem item = new Burger();

        item = new CheeseDecorator(item);
        item = new BaconDecorator(item);
        item = new AvocadoDecorator(item);

        assertEquals("Burger + Cheese + Bacon + Avocado",
                item.getName());

        assertEquals(15.99, item.getPrice(), 0.001,
                "The total should include all three toppings");
    }

    @Test
    void testOriginalItemRemainsUnchanged() {

        MenuItem original = new Burger();

        MenuItem customized = new CheeseDecorator(original);

        assertEquals("Burger", original.getName());
        assertEquals(9.99, original.getPrice(), 0.001);
        assertEquals(11.49, customized.getPrice(), 0.001);
    }
}