package com.task2.rocketlaunch.core;

import com.task2.rocketlaunch.exceptions.MissionFailureException;
import com.task2.rocketlaunch.utils.Logger;

public class FailureState implements IRocketState {
    @Override
    public void handle(Rocket rocket, int seconds) {
        try {
            throw new MissionFailureException("Mission Failed due to insufficient fuel.");
        } catch (MissionFailureException e) {
            rocket.notifyObservers("[ERROR] " + e.getMessage());
            Logger.error(e.getMessage());
        }
    }

    @Override
    public String getName() {
        return "Failure";
    }
}
