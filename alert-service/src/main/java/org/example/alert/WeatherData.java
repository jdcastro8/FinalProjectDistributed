package org.example.alert;

public record WeatherData(
        double latitude,
        double longitude,
        double temperature,
        double windSpeed,
        int weatherCode
) {
}