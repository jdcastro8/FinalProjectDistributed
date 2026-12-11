package org.example.weather;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeatherEventTest {

    @Test
    void testBuildWeatherEvent() {

        WeatherEvent event = new WeatherEvent.Builder()
                .latitude(34.10)
                .longitude(-117.81)
                .temperature(25.0)
                .windSpeed(15.0)
                .weatherCode(0)
                .build();

        assertEquals(34.10, event.getLatitude(), 0.001);
        assertEquals(-117.81, event.getLongitude(), 0.001);
        assertEquals(25.0, event.getTemperature(), 0.001);
        assertEquals(15.0, event.getWindSpeed(), 0.001);
        assertEquals(0, event.getWeatherCode());
    }

    @Test
    void testBuilderCreatesIndependentEvents() {

        WeatherEvent.Builder builder =
                new WeatherEvent.Builder();

        WeatherEvent first = builder
                .temperature(20.0)
                .build();

        WeatherEvent second = builder
                .temperature(35.0)
                .build();

        assertEquals(20.0, first.getTemperature(), 0.001);
        assertEquals(35.0, second.getTemperature(), 0.001);
        assertNotSame(first, second);
    }
}