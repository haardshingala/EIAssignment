package com.task2.rocketlaunch.core;

import com.task2.rocketlaunch.exceptions.FuelDepletedException;
import com.task2.rocketlaunch.utils.Logger;

public class StageTwoState implements IRocketState {
    @Override
    public void handle(Rocket rocket, int seconds) {
        for (int i = 0; i < seconds; i++) {
            rocket.setFuel(rocket.getFuel() - 1);
            rocket.setAltitude(rocket.getAltitude() + 20);
            rocket.setSpeed(rocket.getSpeed() + 500);

            rocket.notifyObservers("Stage 2 | Fuel: " + rocket.getFuel() +
                    "% | Altitude: " + rocket.getAltitude() +
                    " km | Speed: " + rocket.getSpeed() + " km/h");

            Logger.info("Stage 2 tick processed");

            if (rocket.getFuel() <= 0) {
                rocket.setState(new FailureState());
                throw new FuelDepletedException("Stage 2 failed: fuel depleted.");
            }

            if (rocket.getAltitude() >= 200) {
                rocket.setState(new OrbitState());
                Logger.info("Rocket successfully reached orbit.");
                rocket.getState().handle(rocket, 0);
                return;
            }
        }
    }

    @Override
    public String getName() {
        return "Stage 2";
    }
}
