package com.task2.rocketlaunch.simulation;

import com.task2.rocketlaunch.core.*;
import com.task2.rocketlaunch.exceptions.InvalidCommandException;
import com.task2.rocketlaunch.exceptions.MissionFailureException;
import com.task2.rocketlaunch.observers.ConsoleObserver;
import com.task2.rocketlaunch.observers.LoggerObserver;
import com.task2.rocketlaunch.utils.Logger;

public class Simulator {
    private final Rocket rocket;
    private boolean checksCompleted = false;
    private boolean missionEnded = false;

    public Simulator() {
        this.rocket = new Rocket();
        rocket.attachObserver(new ConsoleObserver());
        rocket.attachObserver(new LoggerObserver());
        rocket.setState(new PreLaunchState());
    }

    public void handleCommand(String input) {
        try {
            String[] parts = input.split(" ");
            String cmd = parts[0].toLowerCase();

            if (missionEnded) {
                throw new InvalidCommandException("Mission already ended. Restart the program.");
            }

            switch (cmd) {
                case "start_checks":
                    new StartChecksCommand(rocket).execute();
                    checksCompleted = true;
                    Logger.info("Pre-launch checks executed successfully.");
                    break;

                case "launch":
                    if (!checksCompleted) {
                        throw new InvalidCommandException("Cannot launch before start_checks.");
                    }
                    new LaunchCommand(rocket).execute();
                    break;

                case "fast_forward":
                    if (parts.length == 2) {
                        try {
                            int seconds = Integer.parseInt(parts[1]);
                            if (seconds <= 0) {
                                throw new InvalidCommandException("Fast forward value must be positive.");
                            }
                            new FastForwardCommand(rocket, seconds).execute();
                        } catch (NumberFormatException e) {
                            throw new InvalidCommandException("Invalid number format for fast_forward.");
                        }
                    } else {
                        throw new InvalidCommandException("Usage: fast_forward X");
                    }
                    break;

                default:
                    throw new InvalidCommandException("Unknown command: " + input);
            }
        } catch (InvalidCommandException e) {
            rocket.notifyObservers("[ERROR] " + e.getMessage());
            Logger.error(e.getMessage());
        } catch (MissionFailureException e) {
            rocket.notifyObservers("[ERROR] " + e.getMessage());
            Logger.error("Mission failed: " + e.getMessage());
            missionEnded = true;
        }
    }

    public void endMission() {
        missionEnded = true;
    }
}
