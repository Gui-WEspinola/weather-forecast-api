package com.guiw_espinola.weather_forecast_service.integration.client.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record DailyWeatherDataResponse(
        @JsonProperty("time") List<String> date,
        @JsonProperty("temperature_2m_max") List<Double> maxTemperature,
        @JsonProperty("temperature_2m_min") List<Double> minTemperature,
        @JsonProperty("precipitation_sum") List<Double> precipitation,
        @JsonProperty("uv_index_max") List<Double> UVIndex,
        @JsonProperty("sunrise") List<String> sunriseTime
) {
}
