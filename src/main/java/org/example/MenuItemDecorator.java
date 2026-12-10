package org.example;

public abstract class MenuItemDecorator implements MenuItem {

    protected final MenuItem item;

    protected MenuItemDecorator(MenuItem item) {
        this.item = item;
    }

    @Override
    public String getName() {
        return item.getName();
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }
}