package org.example;

public class RestaurantApp {

    public static void main(String[] args) {

        RestaurantConfig config = RestaurantConfig.getInstance();

        System.out.println("Welcome to " + config.getRestaurantName());
        System.out.println("==============================");
        System.out.println("Restaurant Menu");

        MenuItem burger = new BurgerFactory().createItem();
        MenuItem pizza = new PizzaFactory().createItem();
        MenuItem salad = new SaladFactory().createItem();

        System.out.printf("%s: $%.2f%n",
                burger.getName(), burger.getPrice());

        System.out.printf("%s: $%.2f%n",
                pizza.getName(), pizza.getPrice());

        System.out.printf("%s: $%.2f%n",
                salad.getName(), salad.getPrice());

        MenuItem customizedBurger = new CheeseDecorator(burger);
        customizedBurger = new BaconDecorator(customizedBurger);

        System.out.println();
        System.out.println("Customized Order:");

        System.out.printf("%s: $%.2f%n",
                customizedBurger.getName(),
                customizedBurger.getPrice());

        System.out.printf("Restaurant Tax Rate: %.1f%%%n",
                config.getTaxRate() * 100);
    }
}