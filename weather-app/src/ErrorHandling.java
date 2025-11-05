package com.weather;

public class ErrorHandling {
    public static void handleInvalidInput() {
        System.err.println("Invalid input. Please enter a valid city name.");
    }

    public static void handleAPIError() {
        System.err.println("Failed to fetch weather data. Please try again later.");
    }
}
