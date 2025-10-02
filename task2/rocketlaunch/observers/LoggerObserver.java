package com.task2.rocketlaunch.observers;

import com.task2.rocketlaunch.utils.Logger;

public class LoggerObserver implements IObserver {
    @Override
    public void update(String message) {
        Logger.info(message); 
    }
}
