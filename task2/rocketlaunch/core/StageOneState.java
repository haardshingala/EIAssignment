package com.task2.rocketlaunch.core;

import com.task2.rocketlaunch.exceptions.FuelDepletedException;
import com.task2.rocketlaunch.utils.Logger;

public class StageOneState implements IRocketState {
    @Override
    public void handle(Rocket rocket, int seconds) {
        for (int i = 0; i < seconds; i++) {
            rocket.setFuel(rocket.getFuel() - 2);
            rocket.setAltitude(rocket.getAltitude() + 10);
            rocket.setSpeed(rocket.getSpeed() + 1000);

            rocket.notifyObservers("Stage 1 | Fuel: " + rocket.getFuel() +
                    "% | Altitude: " + rocket.getAltitude() +
                    " km | Speed: " + rocket.getSpeed() + " km/h");

            Logger.info("Stage 1 tick processed");

            if (rocket.getFuel() <= 0) {
                rocket.setState(new FailureState());
                throw new FuelDepletedException("Stage 1 failed: fuel depleted.");
            }

            if (rocket.getAltitude() >= 100) {
                rocket.notifyObservers("Stage 1 complete. Entering Stage 2.");
                Logger.info("Transitioning from Stage 1 to Stage 2");
                rocket.setState(new StageTwoState());
                return;
            }
        }
    }

    @Override
    public String getName() {
        return "Stage 1";
    }
}
