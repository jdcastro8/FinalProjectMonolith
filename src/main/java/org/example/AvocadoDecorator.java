package org.example;

public class AvocadoDecorator extends MenuItemDecorator {

    public AvocadoDecorator(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return item.getName() + " + Avocado";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + 2.50;
    }
}