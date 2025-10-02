package com.task2.rocketlaunch.simulation;

import com.task2.rocketlaunch.core.Rocket;
import com.task2.rocketlaunch.core.StageOneState;

public class LaunchCommand implements ICommand {
    private final Rocket rocket;

    public LaunchCommand(Rocket rocket) {
        this.rocket = rocket;
    }

    @Override
    public void execute() {
        rocket.setState(new StageOneState());
        rocket.getState().handle(rocket, 5); // simulate 5 seconds initially
    }
}
