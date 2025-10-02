package com.task2.rocketlaunch.observers;

public class ConsoleObserver implements IObserver {
    @Override
    public void update(String message) {
        System.out.println(message);
    }
}
