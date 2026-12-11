package org.example;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptPrinterTest {

    @Test
    void testReceiptContainsOrderInformation() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream originalOutput = System.out;

        try {

            System.setOut(new PrintStream(output));

            new ReceiptPrinter().printReceipt(order);

        } finally {

            System.setOut(originalOutput);
        }

        String receipt = output.toString();

        assertTrue(receipt.contains("ORDER RECEIPT"));
        assertTrue(receipt.contains("Customer: Julian"));
        assertTrue(receipt.contains("Burger: $9.99"));
        assertTrue(receipt.contains("Subtotal: $9.99"));
        assertTrue(receipt.contains("Tax: $0.95"));
        assertTrue(receipt.contains("Total: $10.94"));
    }
}