package org.example;

public class RestaurantService {

    private final InputHandler input;
    private final MenuService menuService;
    private final ReceiptPrinter receiptPrinter;
    private final PaymentProcessor paymentProcessor;

    public RestaurantService(InputHandler input) {

        this.input = input;
        this.menuService = new MenuService();
        this.receiptPrinter = new ReceiptPrinter();
        this.paymentProcessor = new PaymentProcessor();
    }

    public void start() {

        RestaurantConfig config =
                RestaurantConfig.getInstance();

        System.out.println("==============================");
        System.out.println("Welcome to " + config.getRestaurantName());
        System.out.println("==============================");

        Order order = createOrder();

        order.addObserver(new CustomerNotifier());

        receiptPrinter.printReceipt(order);

        processPayment(order);

        trackOrder(order);

        System.out.println("Thank you for visiting "
                + config.getRestaurantName() + "!");
    }

    private Order createOrder() {

        String customerName = input.readCustomerName();

        OrderBuilder builder = new OrderBuilder()
                .setCustomerName(customerName);

        int itemCount = 0;

        while (true) {

            menuService.displayMenu();

            int choice = input.readChoice(1, 4);

            if (choice == 4) {

                if (itemCount == 0) {

                    System.out.println("Your order is empty.");
                    continue;
                }

                break;
            }

            MenuItem item =
                    menuService.createMenuItem(choice);

            item = customizeItem(item);

            builder.addItem(item);

            itemCount++;

            System.out.printf("Added: %s - $%.2f%n",
                    item.getName(), item.getPrice());
        }

        menuService.displayDiscounts();

        int discountChoice = input.readChoice(1, 4);

        builder.setDiscountStrategy(
                menuService.createDiscount(discountChoice));

        return builder.build();
    }

    private MenuItem customizeItem(MenuItem item) {

        while (true) {

            menuService.displayToppings(item);

            int choice = input.readChoice(1, 4);

            if (choice == 4) {
                return item;
            }

            item = menuService.addTopping(item, choice);
        }
    }

    private void processPayment(Order order) {

        while (!order.isPaid()) {

            double amount = input.readPaymentAmount();

            if (paymentProcessor.processPayment(order, amount)) {

                System.out.println("Payment successful!");

                System.out.printf("Change: $%.2f%n",
                        amount - order.getTotal());

            } else {

                System.out.println(
                        "Payment failed. Please try again.");
            }
        }
    }

    private void trackOrder(Order order) {

        System.out.println();
        System.out.println("Order Status Tracking");

        System.out.println("Initial Status: " + order.getStatus());

        while (!order.getStatus().equals("Completed")) {

            System.out.println(
                    "Press Enter to advance order status.");

            input.waitForEnter();

            order.advanceStatus();
        }

        System.out.println();

        System.out.println("Final Status: " + order.getStatus());
    }
}