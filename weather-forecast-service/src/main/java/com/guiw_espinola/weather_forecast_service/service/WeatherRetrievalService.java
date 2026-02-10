package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.integration.client.WeatherClient;
import com.guiw_espinola.weather_forecast_service.integration.client.response.DailyWeatherResponse;
import com.guiw_espinola.weather_forecast_service.integration.client.response.GeolocationResponse;
import org.springframework.stereotype.Service;

@Service
public class WeatherRetrievalService {

    private final WeatherClient weatherClient;

    public WeatherRetrievalService(WeatherClient weatherClient) {
        this.weatherClient = weatherClient;
    }

    public DailyWeatherResponse retrieveDailyWeather(GeolocationResponse geolocation) {
        return weatherClient.retrieveDailyWeather(
                geolocation.latitude().toString(),
                geolocation.longitude().toString()
        );
    }
}
