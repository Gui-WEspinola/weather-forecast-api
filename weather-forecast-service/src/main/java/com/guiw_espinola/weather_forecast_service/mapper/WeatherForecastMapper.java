package com.guiw_espinola.weather_forecast_service.mapper;

import com.guiw_espinola.weather_forecast_service.controller.response.CurrentWeatherForecastResponse;
import com.guiw_espinola.weather_forecast_service.dto.CurrentWeatherDTO;

import java.util.List;
import java.util.Map;

public class WeatherForecastMapper {

    private static final List<String> NOT_FORMATTABLE_KEYS = List.of(
            "date",
            "UVIndex"
    );

    public static CurrentWeatherForecastResponse toResponse(CurrentWeatherDTO dto, String zipcode){
        CurrentWeatherForecastResponse response = new CurrentWeatherForecastResponse(zipcode);

        response.setDate(extractAndFormatFirstValue(dto, "date"));
        response.setMaxTemperature(extractAndFormatFirstValue(dto, "maxTemperature"));
        response.setMinTemperature(extractAndFormatFirstValue(dto, "minTemperature"));
        response.setPrecipitation(extractAndFormatFirstValue(dto, "precipitation"));
        response.setUVIndex(extractAndFormatFirstValue(dto, "UVIndex"));
        response.setIsRetrievedFromCache(dto.getIsRetrievedFromCache());

        return response;
    }

    private static String extractAndFormatFirstValue(CurrentWeatherDTO dto, String key) {
        Map<String, List<?>> forecast = dto.getWeatherForecast();
        Map<String, String> units = dto.getForecastUnits();

        if (!NOT_FORMATTABLE_KEYS.contains(key) && forecast.containsKey(key)) {
            var forecastList = forecast.get(key);

            if (!forecastList.isEmpty()) {
                String firstValue = String.valueOf(forecastList.getFirst());
                String unit = (units != null) ? units.getOrDefault(key, ""): "";

                return firstValue + " " + unit;
            }
        } else {
            return String.valueOf(forecast.get(key).getFirst());
        }

        return null;
    }
}
