package com.task1.creational.singleton;

public class AppConfig {
    private static AppConfig instance;

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public void displayConfig() {
        System.out.println("Using the same AppConfig instance: " + this.hashCode());
    }
}
