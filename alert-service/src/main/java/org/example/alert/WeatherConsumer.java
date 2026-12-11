package org.example.alert;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WeatherConsumer {

    private final AlertEngine alertEngine;
    private final AlertNotifier notifier;
    private final WeatherMessageParser parser;

    public WeatherConsumer(
            AlertEngine alertEngine,
            AlertNotifier notifier,
            WeatherMessageParser parser) {

        this.alertEngine = alertEngine;
        this.notifier = notifier;
        this.parser = parser;
    }

    @RabbitListener(queues = "weather.events")
    public void receiveWeather(String message) {

        WeatherData weather;

        try {

            weather = parser.parse(message);

        } catch (IllegalArgumentException e) {

            System.err.println(
                    "Invalid weather message: " + e.getMessage());

            return;
        }

        displayWeather(weather);

        List<String> alerts = alertEngine.evaluate(weather);

        if (alerts.isEmpty()) {

            System.out.println(
                    "No dangerous weather conditions detected.");

        } else {

            alerts.forEach(notifier::notifyObservers);
        }

        System.out.println("==============================");
    }

    private void displayWeather(WeatherData weather) {

        System.out.println();
        System.out.println("==============================");
        System.out.println("WEATHER EVENT RECEIVED");
        System.out.println("==============================");

        System.out.println("Latitude: " + weather.latitude());
        System.out.println("Longitude: " + weather.longitude());
        System.out.println("Temperature: "
                + weather.temperature() + " C");
        System.out.println("Wind Speed: "
                + weather.windSpeed() + " km/h");
        System.out.println("Weather Code: "
                + weather.weatherCode());
    }
}