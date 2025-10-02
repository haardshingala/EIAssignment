package com.task2.rocketlaunch.utils;

public class Validator {
    public static boolean isPositiveInteger(String input) {
        try {
            int num = Integer.parseInt(input);
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
