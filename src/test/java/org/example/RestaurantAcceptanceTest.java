package org.example;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantAcceptanceTest {

    private String runApplication(String input) {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOutput = System.out;

        try {

            System.setOut(new PrintStream(output));

            RestaurantApp.run(new Scanner(input));

            return output.toString();

        } finally {

            System.setOut(originalOutput);
        }
    }

    @Test
    void testCompleteCustomerOrder() {

        String input = String.join("\n",
                "Julian",
                "1",
                "1",
                "2",
                "4",
                "2",
                "4",
                "4",
                "2",
                "30",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains("Customer: Julian"));
        assertTrue(output.contains("Burger + Cheese + Bacon"));
        assertTrue(output.contains("Pizza: $12.99"));
        assertTrue(output.contains("Subtotal: $26.48"));
        assertTrue(output.contains("Discount: -$2.65"));
        assertTrue(output.contains("Tax: $2.26"));
        assertTrue(output.contains("Total: $26.09"));
        assertTrue(output.contains("Payment successful!"));
        assertTrue(output.contains("Change: $3.91"));
        assertTrue(output.contains("Final Status: Completed"));
    }

    @Test
    void testCustomerOrderWithoutDiscount() {

        String input = String.join("\n",
                "Alex",
                "3",
                "4",
                "4",
                "1",
                "10",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains("Customer: Alex"));
        assertTrue(output.contains("Salad: $7.99"));
        assertTrue(output.contains("Discount: -$0.00"));
        assertTrue(output.contains("Total: $8.75"));
        assertTrue(output.contains("Payment successful!"));
        assertTrue(output.contains("Final Status: Completed"));
    }

    @Test
    void testInsufficientPaymentAndRetry() {

        String input = String.join("\n",
                "Taylor",
                "1",
                "4",
                "4",
                "1",
                "5",
                "20",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains(
                "Payment failed. Please try again."));

        assertTrue(output.contains("Payment successful!"));
        assertTrue(output.contains("Final Status: Completed"));
    }

    @Test
    void testEmptyOrderCannotCheckout() {

        String input = String.join("\n",
                "Jordan",
                "4",
                "1",
                "4",
                "4",
                "1",
                "20",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains("Your order is empty."));
        assertTrue(output.contains("Burger: $9.99"));
        assertTrue(output.contains("Payment successful!"));
    }

    @Test
    void testInvalidMenuSelection() {

        String input = String.join("\n",
                "Sam",
                "9",
                "abc",
                "1",
                "4",
                "4",
                "1",
                "20",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains(
                "Invalid selection. Please try again."));

        assertTrue(output.contains("Payment successful!"));
        assertTrue(output.contains("Final Status: Completed"));
    }

    @Test
    void testCustomerReceivesAllNotifications() {

        String input = String.join("\n",
                "Morgan",
                "2",
                "4",
                "4",
                "1",
                "20",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains(
                "Notification for Morgan: Your order is now Preparing"));

        assertTrue(output.contains(
                "Notification for Morgan: Your order is now Ready"));

        assertTrue(output.contains(
                "Notification for Morgan: Your order is now Completed"));
    }

    @Test
    void testInvalidCustomerNameAndPayment() {

        String input = String.join("\n",
                "",
                "Casey",
                "1",
                "4",
                "4",
                "1",
                "invalid",
                "NaN",
                "20",
                "",
                "",
                "",
                "");

        String output = runApplication(input);

        assertTrue(output.contains(
                "Please enter a valid name:"));

        assertTrue(output.contains("Customer: Casey"));

        assertTrue(output.contains(
                "Invalid payment amount."));

        assertTrue(output.contains(
                "Payment failed. Please try again."));

        assertTrue(output.contains("Payment successful!"));
    }
}