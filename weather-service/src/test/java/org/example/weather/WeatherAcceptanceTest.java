package org.example.weather;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class WeatherAcceptanceTest {

    private MockMvc mockMvc;
    private OpenMeteoAdapter adapter;
    private RabbitTemplate rabbitTemplate;
    private ObjectMapper mapper;

    @BeforeEach
    void setUp() {

        adapter = mock(OpenMeteoAdapter.class);
        rabbitTemplate = mock(RabbitTemplate.class);
        mapper = new ObjectMapper();

        WeatherPublisher publisher =
                new WeatherPublisher(rabbitTemplate, mapper);

        WeatherFacade facade =
                new WeatherFacade(adapter, publisher);

        WeatherController controller =
                new WeatherController(facade);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    void testSuccessfulWeatherRequest() throws Exception {

        WeatherEvent event = new WeatherEvent.Builder()
                .latitude(34.10)
                .longitude(-117.81)
                .temperature(25.0)
                .windSpeed(15.0)
                .weatherCode(0)
                .build();

        when(adapter.fetchWeather(34.10, -117.81))
                .thenReturn(event);

        mockMvc.perform(get("/api/weather")
                        .param("latitude", "34.10")
                        .param("longitude", "-117.81"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.latitude").value(34.10))
                .andExpect(jsonPath("$.longitude").value(-117.81))
                .andExpect(jsonPath("$.temperature").value(25.0))
                .andExpect(jsonPath("$.windSpeed").value(15.0))
                .andExpect(jsonPath("$.weatherCode").value(0));

        verify(rabbitTemplate).convertAndSend(
                RabbitMQConfig.WEATHER_QUEUE,
                mapper.writeValueAsString(event));
    }

    @Test
    void testInvalidCoordinatesRejected() throws Exception {

        mockMvc.perform(get("/api/weather")
                        .param("latitude", "999")
                        .param("longitude", "-117.81"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(adapter);
        verifyNoInteractions(rabbitTemplate);
    }

    @Test
    void testMissingCoordinatesRejected() throws Exception {

        mockMvc.perform(get("/api/weather")
                        .param("latitude", "34.10"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(adapter);
        verifyNoInteractions(rabbitTemplate);
    }
}