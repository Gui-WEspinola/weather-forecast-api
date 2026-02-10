package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.dto.CurrentWeatherDTO;
import com.guiw_espinola.weather_forecast_service.integration.client.response.GeolocationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Slf4j
@Service
public class WeatherService {

    private final DailyWeatherService dailyWeatherService;
    private final GeolocationRetrievalService geolocationRetrievalService;
    private final CacheManager cacheManager;

    public WeatherService(DailyWeatherService dailyWeatherService, GeolocationRetrievalService geolocationRetrievalService, CacheManager cacheManager) {
        this.dailyWeatherService = dailyWeatherService;
        this.geolocationRetrievalService = geolocationRetrievalService;
        this.cacheManager = cacheManager;
    }

    public CurrentWeatherDTO retrieveWeather(String zipCode) {
        var cache = cacheManager.getCache("weather");

        Cache.ValueWrapper wrapper = Objects.requireNonNull(cache).get(zipCode);

        if (wrapper != null) {
            var currentWeather = (CurrentWeatherDTO) wrapper.get();
            Objects.requireNonNull(currentWeather).setIsRetrievedFromCache(true);
            return currentWeather;
        }

//        var latitude = 	-7.1265;
//        var longitude = -34.8729;
//        var provisoryCoordinates = new GeolocationResponse(latitude, longitude);
        var coordinates = geolocationRetrievalService.getGeolocation(zipCode);
        var currentWeather = retrieveCurrentWeather(coordinates);

        cache.put(zipCode, currentWeather);

        return currentWeather;
    }

    private CurrentWeatherDTO retrieveCurrentWeather(GeolocationResponse coordinates) {
        return dailyWeatherService.retrieveCurrentWeather(coordinates);
    }
}
