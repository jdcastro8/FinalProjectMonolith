package org.example;

public interface OrderObserver {

    void update(String customerName, String status);
}