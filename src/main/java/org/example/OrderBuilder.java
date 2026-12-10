package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderBuilder {

    private String customerName;
    private final List<MenuItem> items = new ArrayList<>();
    private DiscountStrategy discountStrategy = new NoDiscount();

    public OrderBuilder setCustomerName(String customerName) {

        this.customerName = customerName;
        return this;
    }

    public OrderBuilder addItem(MenuItem item) {

        items.add(Objects.requireNonNull(item));
        return this;
    }

    public OrderBuilder setDiscountStrategy(
            DiscountStrategy discountStrategy) {

        this.discountStrategy =
                Objects.requireNonNull(discountStrategy);

        return this;
    }

    public Order build() {

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalStateException(
                    "Customer name is required");
        }

        if (items.isEmpty()) {
            throw new IllegalStateException(
                    "Order must contain at least one item");
        }

        return new Order(customerName, items, discountStrategy);
    }
}