package org.example;

public class Burger implements MenuItem {

    @Override
    public String getName() {
        return "Burger";
    }

    @Override
    public double getPrice() {
        return 9.99;
    }
}