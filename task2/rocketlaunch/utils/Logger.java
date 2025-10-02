package com.task2.rocketlaunch.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class Logger {
    private static final String LOG_FILE = "rocket_log.txt";
   
    public static void info(String message) {
        log("INFO", message);
    }

    public static void error(String message) {
        log("ERROR", message);
    }

    public static void warn(String message) {
        log("WARN", message);
    }

    private static void log(String level, String message) {
        String timestamped = "[" + LocalDateTime.now() + "] [" + level + "] " + message;

        // Print to console for debug
        System.out.println(timestamped);

        // Append to file
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(timestamped);
        } catch (IOException e) {
            System.out.println("[ERROR] Failed to write log: " + e.getMessage());
        }
    }
}
