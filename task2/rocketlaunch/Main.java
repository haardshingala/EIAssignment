package com.task2.rocketlaunch;

import com.task2.rocketlaunch.simulation.Simulator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Simulator simulator = new Simulator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Rocket Launch Simulator");
        System.out.println("Available commands: start_checks, launch, fast_forward X, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting simulator...");
                break;
            }

            simulator.handleCommand(input);
        }

        scanner.close();
    }
}
