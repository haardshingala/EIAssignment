package com.task1.creational.factory;

public class EmailNotification implements Notification {
    @Override
    public void notifyUser(String message) {
        System.out.println("[EMAIL] " + message);
    }
}
