package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderStateTest {

    private Order createOrder() {

        return new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();
    }

    private Order createPaidOrder() {

        Order order = createOrder();

        new PaymentProcessor()
                .processPayment(order, order.getTotal());

        return order;
    }

    @Test
    void testInitialState() {

        Order order = createOrder();

        assertEquals("Pending", order.getStatus());
    }

    @Test
    void testPendingToPreparing() {

        Order order = createPaidOrder();

        order.advanceStatus();

        assertEquals("Preparing", order.getStatus());
    }

    @Test
    void testPreparingToReady() {

        Order order = createPaidOrder();

        order.advanceStatus();
        order.advanceStatus();

        assertEquals("Ready", order.getStatus());
    }

    @Test
    void testReadyToCompleted() {

        Order order = createPaidOrder();

        order.advanceStatus();
        order.advanceStatus();
        order.advanceStatus();

        assertEquals("Completed", order.getStatus());
    }

    @Test
    void testCannotAdvanceUnpaidOrder() {

        Order order = createOrder();

        assertThrows(IllegalStateException.class,
                order::advanceStatus);

        assertEquals("Pending", order.getStatus());
    }

    @Test
    void testCannotAdvanceCompletedOrder() {

        Order order = createPaidOrder();

        order.advanceStatus();
        order.advanceStatus();
        order.advanceStatus();

        assertThrows(IllegalStateException.class,
                order::advanceStatus);

        assertEquals("Completed", order.getStatus());
    }
}