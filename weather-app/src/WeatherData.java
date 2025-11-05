package com.weather;

public class WeatherData {
    private double temperature;
    private double humidity;
    private double windSpeed;
    private String conditions;

    public WeatherData(double temperature, double humidity, double windSpeed, String conditions) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.conditions = conditions;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public String getConditions() {
        return conditions;
    }
}
