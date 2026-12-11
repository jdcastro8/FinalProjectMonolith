package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderBuilderTest {

    @Test
    void testBuildOrder() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .addItem(new Pizza())
                .build();

        assertEquals("Julian", order.getCustomerName());
        assertEquals(2, order.getItems().size());
    }

    @Test
    void testOrderSubtotal() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .addItem(new Pizza())
                .build();

        assertEquals(22.98, order.getSubtotal(), 0.001);
    }

    @Test
    void testCustomizedOrder() {

        MenuItem burger = new CheeseDecorator(new Burger());

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(burger)
                .build();

        assertEquals(11.49, order.getSubtotal(), 0.001);
    }

    @Test
    void testOrderWithDiscount() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .setDiscountStrategy(new StudentDiscount())
                .build();

        assertEquals(8.99,
                order.getDiscountedSubtotal(), 0.001);
    }

    @Test
    void testOrderTax() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        assertEquals(0.95, order.getTax(), 0.001);
    }

    @Test
    void testOrderTotal() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        assertEquals(10.94, order.getTotal(), 0.001);
    }

    @Test
    void testMissingCustomerName() {

        assertThrows(IllegalStateException.class, () ->
                new OrderBuilder()
                        .addItem(new Burger())
                        .build());
    }

    @Test
    void testEmptyOrder() {

        assertThrows(IllegalStateException.class, () ->
                new OrderBuilder()
                        .setCustomerName("Julian")
                        .build());
    }

    @Test
    void testBlankCustomerName() {

        assertThrows(IllegalStateException.class, () ->
                new OrderBuilder()
                        .setCustomerName(" ")
                        .addItem(new Burger())
                        .build());
    }

    @Test
    void testOrderItemsCannotBeModified() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        assertThrows(UnsupportedOperationException.class, () ->
                order.getItems().add(new Pizza()));
    }

    @Test
    void testReceiptAmountsMatchTotal() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new BaconDecorator(
                        new CheeseDecorator(new Burger())))
                .addItem(new Pizza())
                .setDiscountStrategy(new StudentDiscount())
                .build();

        assertEquals(26.48, order.getSubtotal(), 0.001);
        assertEquals(2.65, order.getDiscountAmount(), 0.001);
        assertEquals(2.26, order.getTax(), 0.001);
        assertEquals(26.09, order.getTotal(), 0.001);

        assertEquals(
                order.getSubtotal()
                        - order.getDiscountAmount()
                        + order.getTax(),
                order.getTotal(),
                0.001,
                "Receipt amounts must add up to the final total");
    }
}