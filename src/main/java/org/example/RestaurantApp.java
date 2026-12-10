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

        MenuItem customizedBurger =
                new BaconDecorator(new CheeseDecorator(burger));

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(customizedBurger)
                .addItem(pizza)
                .setDiscountStrategy(new StudentDiscount())
                .build();

        CustomerNotifier notifier = new CustomerNotifier();

        order.addObserver(notifier);

        System.out.println();
        System.out.println("Customer Order");
        System.out.println("==============================");
        System.out.println("Customer: " + order.getCustomerName());

        for (MenuItem item : order.getItems()) {

            System.out.printf("%s: $%.2f%n",
                    item.getName(), item.getPrice());
        }

        System.out.println("------------------------------");

        System.out.printf("Subtotal: $%.2f%n",
                order.getSubtotal());

        System.out.printf("Student Discount: -$%.2f%n",
                order.getDiscountAmount());

        System.out.printf("Tax: $%.2f%n",
                order.getTax());

        System.out.printf("Total: $%.2f%n",
                order.getTotal());

        System.out.println();
        System.out.println("Payment Processing");
        System.out.println("==============================");

        PaymentProcessor processor = new PaymentProcessor();

        boolean paymentSuccessful =
                processor.processPayment(order, order.getTotal());

        if (paymentSuccessful) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed!");
            return;
        }

        System.out.println();
        System.out.println("Order Status Tracking");
        System.out.println("==============================");

        System.out.println("Initial Status: " + order.getStatus());

        order.advanceStatus();
        order.advanceStatus();
        order.advanceStatus();

        System.out.println();
        System.out.println("Final Status: " + order.getStatus());

        System.out.println("Thank you for visiting "
                + config.getRestaurantName() + "!");
    }
}