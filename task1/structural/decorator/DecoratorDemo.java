package com.task1.structural.decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        Beverage espresso = new SimpleBeverage("Espresso", 40.0);
        System.out.println(espresso.getDescription() + " => " + espresso.cost());

        Beverage milkCoffee = new MilkDecorator(espresso);
        System.out.println(milkCoffee.getDescription() + " => " + milkCoffee.cost());

        Beverage sweetMilk = new SugarDecorator(milkCoffee);
        System.out.println(sweetMilk.getDescription() + " => " + sweetMilk.cost());
    }
}
