package com.task1.creational.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        AppConfig config1 = AppConfig.getInstance();
        config1.displayConfig();

        AppConfig config2 = AppConfig.getInstance();
        config2.displayConfig();

        if (config1 == config2) {
            System.out.println("Both are the same instance.");
        } else {
            System.out.println("Different instances.");
        }
    }
}
