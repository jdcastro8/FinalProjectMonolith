package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountStrategyTest {

    @Test
    void testNoDiscount() {

        DiscountStrategy strategy = new NoDiscount();

        assertEquals(100.00,
                strategy.applyDiscount(100.00), 0.001);
    }

    @Test
    void testStudentDiscount() {

        DiscountStrategy strategy = new StudentDiscount();

        assertEquals(90.00,
                strategy.applyDiscount(100.00), 0.001);
    }

    @Test
    void testSeniorDiscount() {

        DiscountStrategy strategy = new SeniorDiscount();

        assertEquals(85.00,
                strategy.applyDiscount(100.00), 0.001);
    }

    @Test
    void testPromotionalDiscount() {

        DiscountStrategy strategy = new PromotionalDiscount();

        assertEquals(80.00,
                strategy.applyDiscount(100.00), 0.001);
    }

    @Test
    void testDiscountOnZeroSubtotal() {

        DiscountStrategy strategy = new StudentDiscount();

        assertEquals(0.00,
                strategy.applyDiscount(0.00), 0.001);
    }

    @Test
    void testChangingDiscountStrategy() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        assertEquals(9.99,
                order.getDiscountedSubtotal(), 0.001);

        order.setDiscountStrategy(new StudentDiscount());

        assertEquals(8.991,
                order.getDiscountedSubtotal(), 0.001);

        order.setDiscountStrategy(new PromotionalDiscount());

        assertEquals(7.992,
                order.getDiscountedSubtotal(), 0.001);
    }
}