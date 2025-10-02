package com.task2.rocketlaunch.simulation;

import com.task2.rocketlaunch.core.Rocket;

public class FastForwardCommand implements ICommand {
    private final Rocket rocket;
    private final int seconds;

    public FastForwardCommand(Rocket rocket, int seconds) {
        this.rocket = rocket;
        this.seconds = seconds;
    }

    @Override
    public void execute() {
        rocket.getState().handle(rocket, seconds);
    }
}
