package com.task2.rocketlaunch.core;

public interface IRocketState {
    void handle(Rocket rocket, int seconds);
    String getName();
}
