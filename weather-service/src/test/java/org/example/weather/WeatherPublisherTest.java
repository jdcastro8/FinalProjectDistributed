package org.example.weather;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WeatherPublisherTest {

    @Test
    void testPublishWeatherEvent() throws Exception {

        RabbitTemplate rabbitTemplate =
                mock(RabbitTemplate.class);

        ObjectMapper mapper = new ObjectMapper();

        WeatherPublisher publisher =
                new WeatherPublisher(rabbitTemplate, mapper);

        WeatherEvent event = new WeatherEvent.Builder()
                .latitude(34.10)
                .longitude(-117.81)
                .temperature(25.0)
                .windSpeed(15.0)
                .weatherCode(0)
                .build();

        publisher.publish(event);

        verify(rabbitTemplate).convertAndSend(
                RabbitMQConfig.WEATHER_QUEUE,
                mapper.writeValueAsString(event));
    }

    @Test
    void testSerializationFailure() throws Exception {

        RabbitTemplate rabbitTemplate =
                mock(RabbitTemplate.class);

        ObjectMapper mapper =
                mock(ObjectMapper.class);

        WeatherEvent event =
                new WeatherEvent.Builder().build();

        when(mapper.writeValueAsString(event))
                .thenThrow(new JsonProcessingException(
                        "Serialization failed") {});

        WeatherPublisher publisher =
                new WeatherPublisher(rabbitTemplate, mapper);

        assertThrows(IllegalStateException.class,
                () -> publisher.publish(event));

        verifyNoInteractions(rabbitTemplate);
    }
}