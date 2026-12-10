package org.example;

public class BurgerFactory extends MenuItemFactory {

    @Override
    public MenuItem createItem() {
        return new Burger();
    }
}