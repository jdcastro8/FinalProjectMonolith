package org.example;

import java.util.List;
import java.util.Objects;

public class Order {

    private final String customerName;
    private final List<MenuItem> items;
    private DiscountStrategy discountStrategy;

    Order(String customerName, List<MenuItem> items,
          DiscountStrategy discountStrategy) {

        this.customerName = customerName;
        this.items = List.copyOf(items);
        this.discountStrategy = discountStrategy;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = Objects.requireNonNull(discountStrategy);
    }

    public double getSubtotal() {

        double subtotal = 0;

        for (MenuItem item : items) {
            subtotal += item.getPrice();
        }

        return subtotal;
    }

    public double getDiscountedSubtotal() {
        return discountStrategy.applyDiscount(getSubtotal());
    }

    public double getDiscountAmount() {
        return getSubtotal() - getDiscountedSubtotal();
    }

    public double getTax() {
        return getDiscountedSubtotal()
                * RestaurantConfig.getInstance().getTaxRate();
    }

    public double getTotal() {
        return Math.round((getDiscountedSubtotal() + getTax()) * 100.0)
                / 100.0;
    }
}