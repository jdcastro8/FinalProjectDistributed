package org.example.alert;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class AlertAcceptanceTest {

    private WeatherConsumer consumer;
    private AlertNotifier.AlertObserver observer;

    @BeforeEach
    void setUp() {

        AlertEngine engine = new AlertEngine();

        AlertNotifier notifier = new AlertNotifier();

        WeatherMessageParser parser =
                new WeatherMessageParser();

        observer = mock(AlertNotifier.AlertObserver.class);

        notifier.addObserver(observer);

        consumer = new WeatherConsumer(
                engine, notifier, parser);
    }

    @Test
    void testNormalWeatherMessage() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81,
                    "temperature": 22.0,
                    "windSpeed": 10.0,
                    "weatherCode": 0
                }
                """;

        consumer.receiveWeather(message);

        verifyNoInteractions(observer);
    }

    @Test
    void testDangerousWeatherMessage() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81,
                    "temperature": 42.0,
                    "windSpeed": 75.0,
                    "weatherCode": 95
                }
                """;

        consumer.receiveWeather(message);

        verify(observer).update("Extreme heat alert");
        verify(observer).update("High wind alert");
        verify(observer).update("Thunderstorm alert");

        verifyNoMoreInteractions(observer);
    }

    @Test
    void testMalformedWeatherMessage() {

        consumer.receiveWeather("Invalid JSON message");

        verifyNoInteractions(observer);
    }

    @Test
    void testIncompleteWeatherMessage() {

        String message = """
                {
                    "latitude": 34.10,
                    "longitude": -117.81
                }
                """;

        consumer.receiveWeather(message);

        verifyNoInteractions(observer);
    }
}