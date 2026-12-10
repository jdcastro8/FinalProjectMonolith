package org.example;

public class PreparingState implements OrderState {

    @Override
    public String getStatus() {
        return "Preparing";
    }

    @Override
    public void next(Order order) {
        order.setState(new ReadyState());
    }
}