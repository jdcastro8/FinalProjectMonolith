package org.example;

public class ReadyState implements OrderState {

    @Override
    public String getStatus() {
        return "Ready";
    }

    @Override
    public void next(Order order) {
        order.setState(new CompletedState());
    }
}