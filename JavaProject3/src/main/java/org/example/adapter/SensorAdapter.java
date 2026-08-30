package org.example.adapter;

public class SensorAdapter implements TemperatureProvider {
    private FahrenheitSensor sensor;

    public SensorAdapter(FahrenheitSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatureCelsius() {
        double fahrenheit = sensor.readFahrenheit();
        return (fahrenheit - 32) * 5 / 9; // Преобразование в Цельсий
    }
}
