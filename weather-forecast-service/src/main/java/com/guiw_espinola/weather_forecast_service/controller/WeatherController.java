package com.guiw_espinola.weather_forecast_service.controller;

import com.guiw_espinola.weather_forecast_service.integration.client.response.NominatimResponse;
import com.guiw_espinola.weather_forecast_service.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{zipCode}")
    public NominatimResponse getWeatherDetails(@PathVariable String zipCode) {
        return weatherService.retrieveWeather(zipCode);
    }
}
