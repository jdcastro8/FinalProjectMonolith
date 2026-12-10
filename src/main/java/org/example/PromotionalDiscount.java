package org.example;

public class PromotionalDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.80;
    }
}