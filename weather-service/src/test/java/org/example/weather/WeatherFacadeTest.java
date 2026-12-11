package org.example.weather;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WeatherFacadeTest {

    @Test
    void testRetrieveAndPublishWeather() throws Exception {

        OpenMeteoAdapter adapter =
                mock(OpenMeteoAdapter.class);

        RabbitTemplate rabbitTemplate =
                mock(RabbitTemplate.class);

        ObjectMapper mapper = new ObjectMapper();

        WeatherEvent event = new WeatherEvent.Builder()
                .latitude(34.10)
                .longitude(-117.81)
                .temperature(25.0)
                .windSpeed(15.0)
                .weatherCode(0)
                .build();

        when(adapter.fetchWeather(34.10, -117.81))
                .thenReturn(event);

        WeatherFacade facade = new WeatherFacade(
                adapter, rabbitTemplate, mapper);

        WeatherEvent result =
                facade.monitorWeather(34.10, -117.81);

        assertSame(event, result);

        verify(adapter).fetchWeather(34.10, -117.81);

        verify(rabbitTemplate).convertAndSend(
                RabbitMQConfig.WEATHER_QUEUE,
                mapper.writeValueAsString(event));
    }

    @Test
    void testApiFailureDoesNotPublishMessage() {

        OpenMeteoAdapter adapter =
                mock(OpenMeteoAdapter.class);

        RabbitTemplate rabbitTemplate =
                mock(RabbitTemplate.class);

        when(adapter.fetchWeather(34.10, -117.81))
                .thenThrow(new IllegalStateException("API unavailable"));

        WeatherFacade facade = new WeatherFacade(
                adapter, rabbitTemplate, new ObjectMapper());

        assertThrows(IllegalStateException.class,
                () -> facade.monitorWeather(34.10, -117.81));

        verifyNoInteractions(rabbitTemplate);
    }
}