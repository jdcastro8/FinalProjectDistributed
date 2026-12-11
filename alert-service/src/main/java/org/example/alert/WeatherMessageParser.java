package org.example.alert;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class WeatherMessageParser {

    private final ObjectMapper mapper =
            new ObjectMapper();

    public WeatherData parse(String message) {

        try {

            JsonNode node = mapper.readTree(message);

            if (node == null
                    || !node.path("latitude").isNumber()
                    || !node.path("longitude").isNumber()
                    || !node.path("temperature").isNumber()
                    || !node.path("windSpeed").isNumber()
                    || !node.path("weatherCode").isIntegralNumber()) {

                throw new IllegalArgumentException(
                        "Missing or invalid weather fields");
            }

            WeatherData weather =
                    mapper.treeToValue(node, WeatherData.class);

            validate(weather);

            return weather;

        } catch (JsonProcessingException e) {

            throw new IllegalArgumentException(
                    "Invalid weather JSON", e);
        }
    }

    private void validate(WeatherData weather) {

        if (!Double.isFinite(weather.latitude())
                || !Double.isFinite(weather.longitude())
                || !Double.isFinite(weather.temperature())
                || !Double.isFinite(weather.windSpeed())
                || weather.latitude() < -90
                || weather.latitude() > 90
                || weather.longitude() < -180
                || weather.longitude() > 180
                || weather.windSpeed() < 0
                || weather.weatherCode() < 0
                || weather.weatherCode() > 99) {

            throw new IllegalArgumentException(
                    "Invalid weather values");
        }
    }
}