package com.task2.rocketlaunch.simulation;

import com.task2.rocketlaunch.core.IRocketState;
import com.task2.rocketlaunch.core.PreLaunchState;
import com.task2.rocketlaunch.core.Rocket;

public class StartChecksCommand implements ICommand {
    private final Rocket rocket;

    public StartChecksCommand(Rocket rocket) {
        this.rocket = rocket;
    }

    @Override
    public void execute() {
        IRocketState state = rocket.getState();
        if (state instanceof PreLaunchState) {
            state.handle(rocket, 0);
        } else {
            rocket.notifyObservers("Checks already completed.");
        }
    }
}
