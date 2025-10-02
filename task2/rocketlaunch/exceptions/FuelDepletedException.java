package com.task2.rocketlaunch.exceptions;


// Exception thrown when the rocket runs out of fuel during the mission.

public class FuelDepletedException extends MissionFailureException {
    public FuelDepletedException(String message) {
        super(message);
    }
}
