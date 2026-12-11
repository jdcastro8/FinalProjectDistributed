package org.example.alert;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlertEngineTest {

    private final AlertEngine engine = new AlertEngine();

    private WeatherData weather(
            double temperature,
            double windSpeed,
            int weatherCode) {

        return new WeatherData(
                34.10,
                -117.81,
                temperature,
                windSpeed,
                weatherCode);
    }

    @Test
    void testNormalWeather() {

        List<String> alerts =
                engine.evaluate(weather(22, 10, 0));

        assertTrue(alerts.isEmpty());
    }

    @Test
    void testExtremeHeat() {

        List<String> alerts =
                engine.evaluate(weather(40, 10, 0));

        assertEquals(
                List.of("Extreme heat alert"), alerts);
    }

    @Test
    void testFreezingTemperature() {

        List<String> alerts =
                engine.evaluate(weather(-5, 10, 0));

        assertEquals(
                List.of("Freezing temperature alert"), alerts);
    }

    @Test
    void testHighWind() {

        List<String> alerts =
                engine.evaluate(weather(20, 65, 0));

        assertEquals(
                List.of("High wind alert"), alerts);
    }

    @Test
    void testThunderstorm() {

        List<String> alerts =
                engine.evaluate(weather(20, 10, 95));

        assertEquals(
                List.of("Thunderstorm alert"), alerts);
    }

    @Test
    void testMultipleAlerts() {

        List<String> alerts =
                engine.evaluate(weather(40, 70, 95));

        assertEquals(
                List.of(
                        "Extreme heat alert",
                        "High wind alert",
                        "Thunderstorm alert"),
                alerts);
    }

    @Test
    void testHeatThreshold() {

        assertTrue(engine.evaluate(
                        weather(35, 10, 0))
                .contains("Extreme heat alert"));

        assertFalse(engine.evaluate(
                        weather(34.9, 10, 0))
                .contains("Extreme heat alert"));
    }

    @Test
    void testWindThreshold() {

        assertTrue(engine.evaluate(
                        weather(20, 50, 0))
                .contains("High wind alert"));

        assertFalse(engine.evaluate(
                        weather(20, 49.9, 0))
                .contains("High wind alert"));
    }
}