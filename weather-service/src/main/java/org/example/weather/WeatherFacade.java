package org.example.weather;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class WeatherFacade {

    private final OpenMeteoAdapter adapter;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public WeatherFacade(OpenMeteoAdapter adapter,
                         RabbitTemplate rabbitTemplate,
                         ObjectMapper objectMapper) {

        this.adapter = adapter;
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public WeatherEvent monitorWeather(double latitude,
                                       double longitude) {

        WeatherEvent event = adapter.fetchWeather(
                latitude, longitude);

        try {

            String message = objectMapper.writeValueAsString(event);

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.WEATHER_QUEUE, message);

            System.out.println("Published weather event: " + message);

        } catch (JsonProcessingException e) {

            throw new IllegalStateException(
                    "Unable to serialize weather event", e);
        }

        return event;
    }
}