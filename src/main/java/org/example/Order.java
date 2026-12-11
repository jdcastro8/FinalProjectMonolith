package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

    private BigDecimal money(double amount) {

        return BigDecimal.valueOf(amount)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public double getSubtotal() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (MenuItem item : items) {

            subtotal = subtotal.add(money(item.getPrice()));
        }

        return subtotal.doubleValue();
    }

    public double getDiscountedSubtotal() {

        return money(getSubtotal())
                .subtract(money(getDiscountAmount()))
                .doubleValue();
    }

    public double getDiscountAmount() {

        double subtotal = getSubtotal();

        double discounted =
                discountStrategy.applyDiscount(subtotal);

        return money(subtotal - discounted).doubleValue();
    }

    public double getTax() {

        return money(getDiscountedSubtotal())
                .multiply(BigDecimal.valueOf(
                        RestaurantConfig.getInstance().getTaxRate()))
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public double getTotal() {

        return money(getDiscountedSubtotal())
                .add(money(getTax()))
                .doubleValue();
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