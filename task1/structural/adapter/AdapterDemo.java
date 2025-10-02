package com.task1.structural.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        ExistingTemperatureSensor legacySensor = new ExistingTemperatureSensor();
        TemperatureReader reader = new TemperatureAdapter(legacySensor);

        double celsius = reader.getTemperatureCelsius();
        System.out.printf("Temperature via adapter: %.2f °C\n", celsius);
    }
}
