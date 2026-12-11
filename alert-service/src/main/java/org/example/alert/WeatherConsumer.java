package org.example.alert;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WeatherConsumer {

    private final AlertEngine alertEngine;
    private final AlertNotifier notifier;
    private final ObjectMapper mapper;

    public WeatherConsumer(
            AlertEngine alertEngine,
            AlertNotifier notifier) {

        this.alertEngine = alertEngine;
        this.notifier = notifier;
        this.mapper = new ObjectMapper();
    }

    @RabbitListener(queues = "weather.events")
    public void receiveWeather(String message) {

        try {

            WeatherData weather =
                    mapper.readValue(message, WeatherData.class);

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

            List<String> alerts = alertEngine.evaluate(weather);

            if (alerts.isEmpty()) {

                System.out.println(
                        "No dangerous weather conditions detected.");

            } else {

                for (String alert : alerts) {

                    notifier.notifyObservers(alert);
                }
            }

            System.out.println("==============================");

        } catch (JsonProcessingException e) {

            System.err.println(
                    "Invalid weather message: " + e.getMessage());
        }
    }
}