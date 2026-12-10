package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentProcessorTest {

    private Order createOrder() {

        return new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();
    }

    @Test
    void testSuccessfulPayment() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        assertTrue(processor.processPayment(
                order, order.getTotal()));

        assertTrue(order.isPaid());
    }

    @Test
    void testInsufficientPayment() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        assertFalse(processor.processPayment(order, 1.00));

        assertFalse(order.isPaid());
    }

    @Test
    void testNegativePayment() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        assertFalse(processor.processPayment(order, -10.00));

        assertFalse(order.isPaid());
    }

    @Test
    void testDuplicatePayment() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        assertTrue(processor.processPayment(
                order, order.getTotal()));

        assertFalse(processor.processPayment(
                order, order.getTotal()));
    }

    @Test
    void testInvalidPaymentAmount() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        assertFalse(processor.processPayment(order, Double.NaN));

        assertFalse(processor.processPayment(
                order, Double.POSITIVE_INFINITY));

        assertFalse(order.isPaid());
    }

    @Test
    void testDiscountCannotChangeAfterPayment() {

        Order order = createOrder();

        PaymentProcessor processor = new PaymentProcessor();

        processor.processPayment(order, order.getTotal());

        assertThrows(IllegalStateException.class, () ->
                order.setDiscountStrategy(new StudentDiscount()));
    }
}