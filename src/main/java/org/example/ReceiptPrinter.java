package org.example;

public class ReceiptPrinter {

    public void printReceipt(Order order) {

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
    }
}