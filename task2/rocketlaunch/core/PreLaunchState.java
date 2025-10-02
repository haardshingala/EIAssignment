package com.task2.rocketlaunch.core;

public class PreLaunchState implements IRocketState {
    @Override
    public void handle(Rocket rocket, int seconds) {
        rocket.notifyObservers("Pre-launch checks complete. All systems Go!");
    }

    @Override
    public String getName() {
        return "Pre-Launch";
    }
}
