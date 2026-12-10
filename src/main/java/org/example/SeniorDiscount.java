package org.example;

public class SeniorDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.85;
    }
}