package com.task2.rocketlaunch.core;

import com.task2.rocketlaunch.observers.IObserver;

import java.util.ArrayList;
import java.util.List;

public class Rocket {
    private IRocketState currentState;
    private double fuel;
    private double altitude;
    private double speed;
    private List<IObserver> observers = new ArrayList<>();

    public Rocket() {
        this.fuel = 100.0;
        this.altitude = 0.0;
        this.speed = 0.0;
    }

    public void setState(IRocketState state) {
        this.currentState = state;
        notifyObservers("State changed to: " + state.getName());
    }

    public IRocketState getState() {
        return currentState;
    }

    public void attachObserver(IObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        for (IObserver obs : observers) {
            obs.update(message);
        }
    }

    public double getFuel() { return fuel; }
    public void setFuel(double fuel) { this.fuel = fuel; }

    public double getAltitude() { return altitude; }
    public void setAltitude(double altitude) { this.altitude = altitude; }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
}
