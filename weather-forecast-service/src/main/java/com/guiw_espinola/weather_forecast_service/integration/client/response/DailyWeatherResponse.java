package com.guiw_espinola.weather_forecast_service.integration.client.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DailyWeatherResponse(
        Double latitude,
        Double longitude,
        @JsonProperty("daily_units") DailyUnitsResponse dailyUnitsResponse,
        @JsonProperty("daily") DailyWeatherDataResponse dailyWeatherDataResponse
) {
}

