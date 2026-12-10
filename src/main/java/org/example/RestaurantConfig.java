package org.example;

public final class RestaurantConfig {

    private static final RestaurantConfig INSTANCE =
            new RestaurantConfig();

    private final String restaurantName = "Bronco Kitchen";
    private final double taxRate = 0.095;

    private RestaurantConfig() {
    }

    public static RestaurantConfig getInstance() {
        return INSTANCE;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public double getTaxRate() {
        return taxRate;
    }
}