package org.example;

public class PizzaFactory extends MenuItemFactory {

    @Override
    public MenuItem createItem() {
        return new Pizza();
    }
}