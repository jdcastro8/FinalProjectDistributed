package org.example.weather;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OpenMeteoAdapter {

    private final RestClient client;

    public OpenMeteoAdapter() {

        this.client = RestClient.builder()
                .baseUrl("https://api.open-meteo.com")
                .build();
    }

    public WeatherEvent fetchWeather(double latitude,
                                     double longitude) {

        JsonNode response = client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current",
                                "temperature_2m,wind_speed_10m,weather_code")
                        .queryParam("temperature_unit", "celsius")
                        .queryParam("wind_speed_unit", "kmh")
                        .build())
                .retrieve()
                .body(JsonNode.class);

        return adapt(response, latitude, longitude);
    }

    public WeatherEvent adapt(JsonNode response,
                              double latitude,
                              double longitude) {

        if (response == null || !response.has("current")) {

            throw new IllegalArgumentException(
                    "Invalid weather API response");
        }

        JsonNode current = response.get("current");

        if (!current.path("temperature_2m").isNumber()
                || !current.path("wind_speed_10m").isNumber()
                || !current.path("weather_code").isIntegralNumber()) {

            throw new IllegalArgumentException(
                    "Missing or invalid weather information");
        }

        return new WeatherEvent.Builder()
                .latitude(latitude)
                .longitude(longitude)
                .temperature(current.get("temperature_2m").asDouble())
                .windSpeed(current.get("wind_speed_10m").asDouble())
                .weatherCode(current.get("weather_code").asInt())
                .build();
    }
}