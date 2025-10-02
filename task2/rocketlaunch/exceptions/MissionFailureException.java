package com.task2.rocketlaunch.exceptions;


// Exception thrown when the mission fails due to conditions like insufficient fuel or system failure.

 
public class MissionFailureException extends RuntimeException {
    public MissionFailureException(String message) {
        super(message);
    }
}
