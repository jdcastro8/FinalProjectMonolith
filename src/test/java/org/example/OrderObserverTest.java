package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderObserverTest {

    private Order createPaidOrder() {

        Order order = new OrderBuilder()
                .setCustomerName("Julian")
                .addItem(new Burger())
                .build();

        new PaymentProcessor()
                .processPayment(order, order.getTotal());

        return order;
    }

    @Test
    void testObserverReceivesNotification() {

        Order order = createPaidOrder();

        CustomerNotifier notifier = new CustomerNotifier();

        order.addObserver(notifier);
        order.advanceStatus();

        assertEquals(1, notifier.getNotifications().size());

        assertEquals(
                "Notification for Julian: Your order is now Preparing",
                notifier.getNotifications().get(0));
    }

    @Test
    void testMultipleObservers() {

        Order order = createPaidOrder();

        CustomerNotifier first = new CustomerNotifier();
        CustomerNotifier second = new CustomerNotifier();

        order.addObserver(first);
        order.addObserver(second);

        order.advanceStatus();

        assertEquals(1, first.getNotifications().size());
        assertEquals(1, second.getNotifications().size());
    }

    @Test
    void testRemoveObserver() {

        Order order = createPaidOrder();

        CustomerNotifier notifier = new CustomerNotifier();

        order.addObserver(notifier);
        order.removeObserver(notifier);

        order.advanceStatus();

        assertTrue(notifier.getNotifications().isEmpty());
    }

    @Test
    void testAllStatusNotifications() {

        Order order = createPaidOrder();

        CustomerNotifier notifier = new CustomerNotifier();

        order.addObserver(notifier);

        order.advanceStatus();
        order.advanceStatus();
        order.advanceStatus();

        assertEquals(3, notifier.getNotifications().size());

        assertTrue(notifier.getNotifications().get(0)
                .endsWith("Preparing"));

        assertTrue(notifier.getNotifications().get(1)
                .endsWith("Ready"));

        assertTrue(notifier.getNotifications().get(2)
                .endsWith("Completed"));
    }

    @Test
    void testDuplicateObserverRegistration() {

        Order order = createPaidOrder();

        CustomerNotifier notifier = new CustomerNotifier();

        order.addObserver(notifier);
        order.addObserver(notifier);

        order.advanceStatus();

        assertEquals(1, notifier.getNotifications().size());
    }
}