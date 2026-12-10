package org.example;

public class CompletedState implements OrderState {

    @Override
    public String getStatus() {
        return "Completed";
    }

    @Override
    public void next(Order order) {

        throw new IllegalStateException(
                "Order has already been completed");
    }
}