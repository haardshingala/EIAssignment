package com.task2.rocketlaunch.utils;

public class ErrorHandler {
    public static void handle(Exception e) {
        System.out.println("[ERROR] " + e.getMessage());
    }
}
