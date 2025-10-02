package com.task2.rocketlaunch.exceptions;

// Exception thrown when the user enters an invalid or unknown command.
 
public class InvalidCommandException extends Exception {
    public InvalidCommandException(String message) {
        super(message);
    }
}
