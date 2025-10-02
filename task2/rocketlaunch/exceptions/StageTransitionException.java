package com.task2.rocketlaunch.exceptions;


// Exception thrown when a stage transition fails or is attempted incorrectly.
 
public class StageTransitionException extends RuntimeException {
    public StageTransitionException(String message) {
        super(message);
    }
}
