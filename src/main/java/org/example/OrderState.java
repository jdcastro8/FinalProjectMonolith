package org.example;

public interface OrderState {

    String getStatus();

    void next(Order order);
}