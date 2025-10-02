package com.task1.creational.factory;

public class SMSNotification implements Notification {
    @Override
    public void notifyUser(String message) {
        System.out.println("[SMS] " + message);
    }
}
