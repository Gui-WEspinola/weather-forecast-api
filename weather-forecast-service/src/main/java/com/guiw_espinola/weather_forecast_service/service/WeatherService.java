package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.integration.client.response.NominatimResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
public class WeatherService {

    private final WeatherRetrievalService weatherRetrievalService;
    private final GeolocationRetrievalService geolocationRetrievalService;

    public WeatherService(WeatherRetrievalService weatherRetrievalService, GeolocationRetrievalService geolocationRetrievalService) {
        this.weatherRetrievalService = weatherRetrievalService;
        this.geolocationRetrievalService = geolocationRetrievalService;
    }

    @Cacheable(value = "weather", key = "#zipCode")
    public NominatimResponse retrieveWeather(String zipCode) {
        return geolocationRetrievalService.getGeolocation(zipCode).getFirst();
    }
}
