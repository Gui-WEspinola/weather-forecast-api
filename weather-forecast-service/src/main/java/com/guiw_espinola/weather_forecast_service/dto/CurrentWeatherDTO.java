package com.guiw_espinola.weather_forecast_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CurrentWeatherDTO {
    @JsonProperty("weather-forecast") private Map<String, List<?>> weatherForecast;
    @JsonProperty("forecast-units") private Map<String, String> forecastUnits;
    @JsonProperty("retrieved-from-cache") private Boolean isRetrievedFromCache = false;

    public CurrentWeatherDTO(Map<String, List<?>> weatherForecast, Map<String, String> forecastUnits) {
        this.weatherForecast = weatherForecast;
        this.forecastUnits = forecastUnits;
    }
}


