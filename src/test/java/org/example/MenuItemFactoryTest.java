package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemFactoryTest {

    @Test
    void testBurgerFactory() {

        MenuItem item = new BurgerFactory().createItem();

        assertInstanceOf(Burger.class, item);
        assertEquals("Burger", item.getName());
        assertEquals(9.99, item.getPrice(), 0.001);
    }

    @Test
    void testPizzaFactory() {

        MenuItem item = new PizzaFactory().createItem();

        assertInstanceOf(Pizza.class, item);
        assertEquals("Pizza", item.getName());
        assertEquals(12.99, item.getPrice(), 0.001);
    }

    @Test
    void testSaladFactory() {

        MenuItem item = new SaladFactory().createItem();

        assertInstanceOf(Salad.class, item);
        assertEquals("Salad", item.getName());
        assertEquals(7.99, item.getPrice(), 0.001);
    }

    @Test
    void testFactoryCreatesSeparateObjects() {

        MenuItemFactory factory = new BurgerFactory();

        assertNotSame(factory.createItem(), factory.createItem(),
                "Each factory call should create a separate menu item");
    }
}