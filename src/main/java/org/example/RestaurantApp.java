package org.example;

import java.util.Scanner;

public class RestaurantApp {

    public static void main(String[] args) {
        run(new Scanner(System.in));
    }

    public static void run(Scanner scanner) {

        RestaurantConfig config = RestaurantConfig.getInstance();

        System.out.println("==============================");
        System.out.println("Welcome to " + config.getRestaurantName());
        System.out.println("==============================");

        System.out.print("Enter your name: ");
        String customerName = scanner.nextLine().trim();

        while (customerName.isBlank()) {
            System.out.print("Please enter a valid name: ");
            customerName = scanner.nextLine().trim();
        }

        OrderBuilder builder = new OrderBuilder()
                .setCustomerName(customerName);

        int itemCount = 0;

        while (true) {

            System.out.println();
            System.out.println("Restaurant Menu");
            System.out.println("1. Burger - $9.99");
            System.out.println("2. Pizza - $12.99");
            System.out.println("3. Salad - $7.99");
            System.out.println("4. Checkout");

            int choice = readChoice(scanner, 1, 4);

            if (choice == 4) {

                if (itemCount == 0) {
                    System.out.println("Your order is empty.");
                    continue;
                }

                break;
            }

            MenuItem item;

            if (choice == 1) {
                item = new BurgerFactory().createItem();
            } else if (choice == 2) {
                item = new PizzaFactory().createItem();
            } else {
                item = new SaladFactory().createItem();
            }

            while (true) {

                System.out.println();
                System.out.println("Customize " + item.getName());
                System.out.println("1. Extra Cheese - $1.50");
                System.out.println("2. Bacon - $2.00");
                System.out.println("3. Avocado - $2.50");
                System.out.println("4. Finish customization");

                int topping = readChoice(scanner, 1, 4);

                if (topping == 1) {
                    item = new CheeseDecorator(item);
                } else if (topping == 2) {
                    item = new BaconDecorator(item);
                } else if (topping == 3) {
                    item = new AvocadoDecorator(item);
                } else {
                    break;
                }
            }

            builder.addItem(item);
            itemCount++;

            System.out.printf("Added: %s - $%.2f%n",
                    item.getName(), item.getPrice());
        }

        System.out.println();
        System.out.println("Select Discount");
        System.out.println("1. No Discount");
        System.out.println("2. Student Discount (10%)");
        System.out.println("3. Senior Discount (15%)");
        System.out.println("4. Promotional Discount (20%)");

        int discountChoice = readChoice(scanner, 1, 4);

        if (discountChoice == 1) {
            builder.setDiscountStrategy(new NoDiscount());
        } else if (discountChoice == 2) {
            builder.setDiscountStrategy(new StudentDiscount());
        } else if (discountChoice == 3) {
            builder.setDiscountStrategy(new SeniorDiscount());
        } else {
            builder.setDiscountStrategy(new PromotionalDiscount());
        }

        Order order = builder.build();

        CustomerNotifier notifier = new CustomerNotifier();
        order.addObserver(notifier);

        System.out.println();
        System.out.println("==============================");
        System.out.println("ORDER RECEIPT");
        System.out.println("==============================");

        System.out.println("Customer: " + order.getCustomerName());

        for (MenuItem item : order.getItems()) {

            System.out.printf("%s: $%.2f%n",
                    item.getName(), item.getPrice());
        }

        System.out.println("------------------------------");

        System.out.printf("Subtotal: $%.2f%n",
                order.getSubtotal());

        System.out.printf("Discount: -$%.2f%n",
                order.getDiscountAmount());

        System.out.printf("Tax: $%.2f%n",
                order.getTax());

        System.out.printf("Total: $%.2f%n",
                order.getTotal());

        PaymentProcessor processor = new PaymentProcessor();

        while (!order.isPaid()) {

            System.out.print("Enter payment amount: ");

            try {

                double amount = Double.parseDouble(
                        scanner.nextLine().trim());

                if (processor.processPayment(order, amount)) {

                    System.out.println("Payment successful!");

                    System.out.printf("Change: $%.2f%n",
                            amount - order.getTotal());

                } else {

                    System.out.println(
                            "Payment failed. Please try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid payment amount.");
            }
        }

        System.out.println();
        System.out.println("Order Status Tracking");
        System.out.println("Initial Status: " + order.getStatus());

        while (!order.getStatus().equals("Completed")) {

            System.out.println("Press Enter to advance order status.");
            scanner.nextLine();

            order.advanceStatus();
        }

        System.out.println();
        System.out.println("Final Status: " + order.getStatus());

        System.out.println("Thank you for visiting "
                + config.getRestaurantName() + "!");
    }

    private static int readChoice(
            Scanner scanner, int minimum, int maximum) {

        while (true) {

            System.out.print("Enter choice: ");

            try {

                int choice = Integer.parseInt(
                        scanner.nextLine().trim());

                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }

            } catch (NumberFormatException e) {
            }

            System.out.println(
                    "Invalid selection. Please try again.");
        }
    }
}