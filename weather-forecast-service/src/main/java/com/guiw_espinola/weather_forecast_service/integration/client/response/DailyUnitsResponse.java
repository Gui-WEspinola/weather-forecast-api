package com.guiw_espinola.weather_forecast_service.integration.client.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DailyUnitsResponse(
        @JsonProperty("time") String date,
        @JsonProperty("temperature_2m_max") String maxTemperature,
        @JsonProperty("temperature_2m_min") String minTemperature,
        @JsonProperty("precipitation_sum") String precipitation,
        @JsonProperty("uv_index_max") String UVIndex,
        @JsonProperty("sunrise") String sunriseTime
) {}
