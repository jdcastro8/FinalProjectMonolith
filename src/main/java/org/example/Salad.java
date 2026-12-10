package org.example;

public class Salad implements MenuItem {

    @Override
    public String getName() {
        return "Salad";
    }

    @Override
    public double getPrice() {
        return 7.99;
    }
}