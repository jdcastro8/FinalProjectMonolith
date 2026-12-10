package org.example;

public class StudentDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.90;
    }
}