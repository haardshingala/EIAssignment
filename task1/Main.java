package com.task1;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.task1.util.LoggerUtil;
import com.task1.creational.factory.FactoryDemo;
import com.task1.creational.singleton.SingletonDemo;
import com.task1.behavioral.strategy.StrategyDemo;
import com.task1.behavioral.observer.ObserverDemo;
import com.task1.structural.adapter.AdapterDemo;
import com.task1.structural.decorator.DecoratorDemo;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = getUserChoice(scanner);

            try {
                switch (choice) {
                    case 1: LoggerUtil.info("Observer Pattern Demo"); ObserverDemo.main(args); break;
                    case 2: LoggerUtil.info("Strategy Pattern Demo"); StrategyDemo.main(args); break;
                    case 3: LoggerUtil.info("Factory Pattern Demo"); FactoryDemo.main(args); break;
                    case 4: LoggerUtil.info("Singleton Pattern Demo"); SingletonDemo.main(args); break;
                    case 5: LoggerUtil.info("Adapter Pattern Demo"); AdapterDemo.main(args); break;
                    case 6: LoggerUtil.info("Decorator Pattern Demo"); DecoratorDemo.main(args); break;
                    case 0: LoggerUtil.info("Exiting program."); break;
                    default: LoggerUtil.warning("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                LoggerUtil.error("Error: " + e.getMessage());
            }

            if (choice != 0) {
                LoggerUtil.info("Press Enter to continue...");
                scanner.nextLine(); // consume newline
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void displayMenu() {
        LoggerUtil.info("\n Design Patterns Demo");
        LoggerUtil.info("1. Observer Pattern");
        LoggerUtil.info("2. Strategy Pattern");
        LoggerUtil.info("3. Factory Pattern");
        LoggerUtil.info("4. Singleton Pattern");
        LoggerUtil.info("5. Adapter Pattern");
        LoggerUtil.info("6. Decorator Pattern");
        LoggerUtil.info("0. Exit");
        LoggerUtil.info("Enter your choice: ");
    }

    private static int getUserChoice(Scanner scanner) {
        while (true) {
            try { return scanner.nextInt(); } 
            catch (InputMismatchException e) {
                LoggerUtil.warning("Invalid input. Enter a number.");
                scanner.next(); // consume invalid input
            }
        }
    }
}
