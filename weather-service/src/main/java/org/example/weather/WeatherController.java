package org.example.weather;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class WeatherController {

    private final WeatherFacade facade;

    public WeatherController(WeatherFacade facade) {

        this.facade = facade;
    }

    @GetMapping("/api/weather")
    public WeatherEvent getWeather(
            @RequestParam("latitude") double latitude,
            @RequestParam("longitude") double longitude) {

        if (!Double.isFinite(latitude)
                || !Double.isFinite(longitude)
                || latitude < -90
                || latitude > 90
                || longitude < -180
                || longitude > 180) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid coordinates");
        }

        return facade.monitorWeather(latitude, longitude);
    }
}