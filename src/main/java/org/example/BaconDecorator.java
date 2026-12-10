package org.example;

public class BaconDecorator extends MenuItemDecorator {

    public BaconDecorator(MenuItem item) {
        super(item);
    }

    @Override
    public String getName() {
        return item.getName() + " + Bacon";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + 2.00;
    }
}