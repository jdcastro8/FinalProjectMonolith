package org.example;

public class SaladFactory extends MenuItemFactory {

    @Override
    public MenuItem createItem() {
        return new Salad();
    }
}