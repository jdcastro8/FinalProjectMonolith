package org.example;

public class PendingState implements OrderState {

    @Override
    public String getStatus() {
        return "Pending";
    }

    @Override
    public void next(Order order) {

        if (!order.isPaid()) {
            throw new IllegalStateException(
                    "Order must be paid before preparation");
        }

        order.setState(new PreparingState());
    }
}