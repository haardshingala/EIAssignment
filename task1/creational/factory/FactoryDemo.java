package com.task1.creational.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        Notification email = NotificationFactory.createNotification("EMAIL");
        Notification sms = NotificationFactory.createNotification("SMS");

        email.notifyUser("Welcome to the system! (email)");
        sms.notifyUser("Welcome to the system! (sms)");
    }
}
