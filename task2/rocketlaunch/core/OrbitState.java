package com.task2.rocketlaunch.core;

public class OrbitState implements IRocketState {
    @Override
    public void handle(Rocket rocket, int seconds) {
        rocket.notifyObservers("Orbit achieved! Mission Successful.");
    }

    @Override
    public String getName() {
        return "Orbit";
    }
}
