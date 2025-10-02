package com.task1.structural.adapter;

public class TemperatureAdapter implements TemperatureReader {
    private final ExistingTemperatureSensor legacy;

    public TemperatureAdapter(ExistingTemperatureSensor legacy) {
        this.legacy = legacy;
    }

    @Override
    public double getTemperatureCelsius() {
        double f = legacy.readFahrenheit();
        return (f - 32) * 5.0 / 9.0;
    }
}
