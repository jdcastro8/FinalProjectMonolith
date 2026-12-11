package org.example;

import java.util.Scanner;

public class RestaurantApp {

    public static void main(String[] args) {

        run(new Scanner(System.in));
    }

    public static void run(Scanner scanner) {

        InputHandler input = new InputHandler(scanner);

        RestaurantService service =
                new RestaurantService(input);

        service.start();
    }
}