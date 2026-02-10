package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.dto.CurrentWeatherDTO;
import com.guiw_espinola.weather_forecast_service.integration.client.response.DailyWeatherResponse;
import com.guiw_espinola.weather_forecast_service.integration.client.response.GeolocationResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import static com.guiw_espinola.weather_forecast_service.utils.RecordUtils.toMap;
import static java.util.Arrays.stream;

@Service
public class DailyWeatherService {

    private final WeatherRetrievalService weatherRetrievalService;

    public DailyWeatherService(WeatherRetrievalService weatherRetrievalService) {
        this.weatherRetrievalService = weatherRetrievalService;
    }

    public CurrentWeatherDTO retrieveCurrentWeather(GeolocationResponse coordinates) {
        DailyWeatherResponse dailyWeatherResponse = weatherRetrievalService.retrieveDailyWeather(coordinates);

        Map<String, List<?>> weeklyWeather = toMap(dailyWeatherResponse.dailyWeatherDataResponse());
        Map<String, String> forecastUnits = toMap(dailyWeatherResponse.dailyUnitsResponse());

        return new CurrentWeatherDTO(weeklyWeather, forecastUnits);
    }
}
