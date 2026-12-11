package org.example.weather;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WeatherFacadeTest {

    @Test
    void testRetrieveAndPublishWeather() {

        OpenMeteoAdapter adapter =
                mock(OpenMeteoAdapter.class);

        WeatherPublisher publisher =
                mock(WeatherPublisher.class);

        WeatherEvent event = new WeatherEvent.Builder()
                .latitude(34.10)
                .longitude(-117.81)
                .temperature(25.0)
                .windSpeed(15.0)
                .weatherCode(0)
                .build();

        when(adapter.fetchWeather(34.10, -117.81))
                .thenReturn(event);

        WeatherFacade facade =
                new WeatherFacade(adapter, publisher);

        WeatherEvent result =
                facade.monitorWeather(34.10, -117.81);

        assertSame(event, result);

        verify(adapter).fetchWeather(34.10, -117.81);
        verify(publisher).publish(event);
    }

    @Test
    void testApiFailureDoesNotPublishMessage() {

        OpenMeteoAdapter adapter =
                mock(OpenMeteoAdapter.class);

        WeatherPublisher publisher =
                mock(WeatherPublisher.class);

        when(adapter.fetchWeather(34.10, -117.81))
                .thenThrow(new IllegalStateException(
                        "API unavailable"));

        WeatherFacade facade =
                new WeatherFacade(adapter, publisher);

        assertThrows(IllegalStateException.class,
                () -> facade.monitorWeather(34.10, -117.81));

        verifyNoInteractions(publisher);
    }
}