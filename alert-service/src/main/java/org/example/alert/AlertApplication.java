package org.example.alert;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AlertApplication {

    public static void main(String[] args) {

        SpringApplication.run(AlertApplication.class, args);
    }

    @Bean
    public Queue weatherQueue() {

        return new Queue("weather.events", true);
    }
}