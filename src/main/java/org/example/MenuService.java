package org.example;

public class MenuService {

    public void displayMenu() {

        System.out.println();
        System.out.println("Restaurant Menu");
        System.out.println("1. Burger - $9.99");
        System.out.println("2. Pizza - $12.99");
        System.out.println("3. Salad - $7.99");
        System.out.println("4. Checkout");
    }

    public MenuItem createMenuItem(int choice) {

        MenuItemFactory factory = switch (choice) {

            case 1 -> new BurgerFactory();
            case 2 -> new PizzaFactory();
            case 3 -> new SaladFactory();

            default -> throw new IllegalArgumentException(
                    "Invalid menu item");
        };

        return factory.createItem();
    }

    public void displayToppings(MenuItem item) {

        System.out.println();
        System.out.println("Customize " + item.getName());
        System.out.println("1. Extra Cheese - $1.50");
        System.out.println("2. Bacon - $2.00");
        System.out.println("3. Avocado - $2.50");
        System.out.println("4. Finish customization");
    }

    public MenuItem addTopping(MenuItem item, int choice) {

        return switch (choice) {

            case 1 -> new CheeseDecorator(item);
            case 2 -> new BaconDecorator(item);
            case 3 -> new AvocadoDecorator(item);

            default -> throw new IllegalArgumentException(
                    "Invalid topping");
        };
    }

    public void displayDiscounts() {

        System.out.println();
        System.out.println("Select Discount");
        System.out.println("1. No Discount");
        System.out.println("2. Student Discount (10%)");
        System.out.println("3. Senior Discount (15%)");
        System.out.println("4. Promotional Discount (20%)");
    }

    public DiscountStrategy createDiscount(int choice) {

        return switch (choice) {

            case 1 -> new NoDiscount();
            case 2 -> new StudentDiscount();
            case 3 -> new SeniorDiscount();
            case 4 -> new PromotionalDiscount();

            default -> throw new IllegalArgumentException(
                    "Invalid discount");
        };
    }
}