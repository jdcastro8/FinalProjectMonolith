package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {

    private final String customerName;
    private final List<MenuItem> items;
    private DiscountStrategy discountStrategy;

    private final List<OrderObserver> observers = new ArrayList<>();

    private OrderState state = new PendingState();

    private boolean paid = false;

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

        if (paid) {
            throw new IllegalStateException(
                    "Cannot change discount after payment");
        }

        this.discountStrategy =
                Objects.requireNonNull(discountStrategy);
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

        return Math.round(
                (getDiscountedSubtotal() + getTax()) * 100.0)
                / 100.0;
    }

    public boolean isPaid() {
        return paid;
    }

    void markAsPaid() {
        paid = true;
    }

    public String getStatus() {
        return state.getStatus();
    }

    void setState(OrderState state) {

        this.state = Objects.requireNonNull(state);

        notifyObservers();
    }

    public void advanceStatus() {
        state.next(this);
    }

    public void addObserver(OrderObserver observer) {

        Objects.requireNonNull(observer);

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {

        for (OrderObserver observer : List.copyOf(observers)) {
            observer.update(customerName, getStatus());
        }
    }
}