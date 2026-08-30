package org.example.adapter;

public class FahrenheitSensor {
    private double fahrenheit;

    public FahrenheitSensor(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    public double readFahrenheit() {
        return fahrenheit;
    }
}
