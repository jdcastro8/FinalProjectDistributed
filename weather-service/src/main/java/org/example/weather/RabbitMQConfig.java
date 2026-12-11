package org.example.weather;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String WEATHER_QUEUE = "weather.events";

    @Bean
    public Queue weatherQueue() {

        return new Queue(WEATHER_QUEUE, true);
    }
}