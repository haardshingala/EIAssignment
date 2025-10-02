package com.task1.behavioral.observer;


public class ObserverDemo {
    public static void main(String[] args) {
        Stock google = new Stock("GOOGLE", 2800.50);

        Investor inv1 = new Investor("Haard");
        Investor inv2 = new Investor("Hetvi");

        google.attach(inv1);
        google.attach(inv2);

        google.setPrice(2815.75);

        google.detach(inv1);

        google.setPrice(2850.20);
    }
}
