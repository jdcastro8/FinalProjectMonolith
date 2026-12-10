package org.example;

import java.util.ArrayList;
import java.util.List;

public class CustomerNotifier implements OrderObserver {

    private final List<String> notifications = new ArrayList<>();

    @Override
    public void update(String customerName, String status) {

        String message = "Notification for " + customerName
                + ": Your order is now " + status;

        notifications.add(message);

        System.out.println(message);
    }

    public List<String> getNotifications() {
        return List.copyOf(notifications);
    }
}