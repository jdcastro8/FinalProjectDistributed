package org.example.alert;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeatherMessageParserTest {

    private final WeatherMessageParser parser =
            new WeatherMessageParser();

    @Test
    void testValidWeatherMessage() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81,
                    "temperature": 25.0,
                    "windSpeed": 15.0,
                    "weatherCode": 0
                }
                """;

        WeatherData weather = parser.parse(message);

        assertEquals(34.10, weather.latitude(), 0.001);
        assertEquals(-117.81, weather.longitude(), 0.001);
        assertEquals(25.0, weather.temperature(), 0.001);
        assertEquals(15.0, weather.windSpeed(), 0.001);
        assertEquals(0, weather.weatherCode());
    }

    @Test
    void testMissingWeatherFields() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81
                }
                """;

        assertThrows(IllegalArgumentException.class,
                () -> parser.parse(message));
    }

    @Test
    void testInvalidWeatherValues() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81,
                    "temperature": 25.0,
                    "windSpeed": -15.0,
                    "weatherCode": 0
                }
                """;

        assertThrows(IllegalArgumentException.class,
                () -> parser.parse(message));
    }
}