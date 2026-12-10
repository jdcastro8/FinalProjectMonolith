package org.example;

public class Pizza implements MenuItem {

    @Override
    public String getName() {
        return "Pizza";
    }

    @Override
    public double getPrice() {
        return 12.99;
    }
}