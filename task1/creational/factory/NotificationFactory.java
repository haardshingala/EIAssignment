package com.task1.creational.factory;

public final class NotificationFactory {
    private NotificationFactory() {}

    public static Notification createNotification(String type) {
        if (type == null) throw new IllegalArgumentException("type required");
        switch (type.toUpperCase()) {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
