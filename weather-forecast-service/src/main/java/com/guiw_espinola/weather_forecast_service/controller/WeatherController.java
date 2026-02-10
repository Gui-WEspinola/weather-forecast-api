package com.guiw_espinola.weather_forecast_service.controller;

import com.guiw_espinola.weather_forecast_service.controller.response.CurrentWeatherForecastResponse;
import com.guiw_espinola.weather_forecast_service.dto.CurrentWeatherDTO;
import com.guiw_espinola.weather_forecast_service.mapper.WeatherForecastMapper;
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
    public CurrentWeatherForecastResponse getWeatherDetails(@PathVariable String zipCode) {
        long startTime = System.currentTimeMillis();

        CurrentWeatherDTO response = weatherService.retrieveWeather(zipCode);

        long duration = System.currentTimeMillis() - startTime;

        System.out.println(">>> Tempo de execução para o CEP " + zipCode + ": " + duration + "ms");

        return WeatherForecastMapper.toResponse(response, zipCode);
    }
}