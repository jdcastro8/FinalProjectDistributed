package org.example.weather;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OpenMeteoAdapterTest {

    private final OpenMeteoAdapter adapter =
            new OpenMeteoAdapter();

    private final ObjectMapper mapper =
            new ObjectMapper();

    @Test
    void testAdaptWeatherResponse() throws Exception {

        String json = """
                {
                    "current": {
                        "temperature_2m": 25.5,
                        "wind_speed_10m": 18.2,
                        "weather_code": 1
                    }
                }
                """;

        JsonNode response = mapper.readTree(json);

        WeatherEvent event =
                adapter.adapt(response, 34.10, -117.81);

        assertEquals(25.5, event.getTemperature(), 0.001);
        assertEquals(18.2, event.getWindSpeed(), 0.001);
        assertEquals(1, event.getWeatherCode());
        assertEquals(34.10, event.getLatitude(), 0.001);
        assertEquals(-117.81, event.getLongitude(), 0.001);
    }

    @Test
    void testMissingCurrentWeather() throws Exception {

        JsonNode response = mapper.readTree("{}");

        assertThrows(IllegalArgumentException.class,
                () -> adapter.adapt(response, 34.10, -117.81));
    }

    @Test
    void testMissingWeatherFields() throws Exception {

        JsonNode response = mapper.readTree("""
                {
                    "current": {
                        "temperature_2m": 25.5
                    }
                }
                """);

        assertThrows(IllegalArgumentException.class,
                () -> adapter.adapt(response, 34.10, -117.81));
    }
}