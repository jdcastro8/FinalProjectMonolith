package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuServiceTest {

    private final MenuService service = new MenuService();

    @Test
    void testCreateBurger() {

        assertInstanceOf(Burger.class,
                service.createMenuItem(1));
    }

    @Test
    void testCreatePizza() {

        assertInstanceOf(Pizza.class,
                service.createMenuItem(2));
    }

    @Test
    void testCreateSalad() {

        assertInstanceOf(Salad.class,
                service.createMenuItem(3));
    }

    @Test
    void testInvalidMenuItem() {

        assertThrows(IllegalArgumentException.class,
                () -> service.createMenuItem(9));
    }

    @Test
    void testAddToppings() {

        MenuItem item = service.createMenuItem(1);

        item = service.addTopping(item, 1);
        item = service.addTopping(item, 2);

        assertEquals("Burger + Cheese + Bacon",
                item.getName());

        assertEquals(13.49, item.getPrice(), 0.001);
    }

    @Test
    void testInvalidTopping() {

        assertThrows(IllegalArgumentException.class,
                () -> service.addTopping(new Burger(), 9));
    }

    @Test
    void testDiscountSelection() {

        assertInstanceOf(NoDiscount.class,
                service.createDiscount(1));

        assertInstanceOf(StudentDiscount.class,
                service.createDiscount(2));

        assertInstanceOf(SeniorDiscount.class,
                service.createDiscount(3));

        assertInstanceOf(PromotionalDiscount.class,
                service.createDiscount(4));
    }

    @Test
    void testInvalidDiscount() {

        assertThrows(IllegalArgumentException.class,
                () -> service.createDiscount(9));
    }
}