package org.example;

public class PaymentProcessor {

    public boolean processPayment(Order order, double amount) {

        if (order.isPaid()) {
            return false;
        }

        if (!Double.isFinite(amount) || amount < order.getTotal()) {
            return false;
        }

        order.markAsPaid();

        return true;
    }
}