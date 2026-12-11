package org.example;

import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readCustomerName() {

        System.out.print("Enter your name: ");

        String name = scanner.nextLine().trim();

        while (name.isBlank()) {

            System.out.print("Please enter a valid name: ");

            name = scanner.nextLine().trim();
        }

        return name;
    }

    public int readChoice(int minimum, int maximum) {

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

    public double readPaymentAmount() {

        while (true) {

            System.out.print("Enter payment amount: ");

            try {

                return Double.parseDouble(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid payment amount.");
            }
        }
    }

    public void waitForEnter() {
        scanner.nextLine();
    }
}