package com.task1.structural.decorator;

public class SimpleBeverage implements Beverage {
    private final String name;
    private final double basePrice;

    public SimpleBeverage(String name, double basePrice) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("name required");
        if (basePrice < 0) throw new IllegalArgumentException("basePrice must be >= 0");
        this.name = name;
        this.basePrice = basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double cost() {
        return basePrice;
    }
}
