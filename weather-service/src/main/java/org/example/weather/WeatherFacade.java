package org.example.weather;

import org.springframework.stereotype.Service;

@Service
public class WeatherFacade {

    private final OpenMeteoAdapter adapter;
    private final WeatherPublisher publisher;

    public WeatherFacade(
            OpenMeteoAdapter adapter,
            WeatherPublisher publisher) {

        this.adapter = adapter;
        this.publisher = publisher;
    }

    public WeatherEvent monitorWeather(
            double latitude,
            double longitude) {

        WeatherEvent event =
                adapter.fetchWeather(latitude, longitude);

        publisher.publish(event);

        return event;
    }
}