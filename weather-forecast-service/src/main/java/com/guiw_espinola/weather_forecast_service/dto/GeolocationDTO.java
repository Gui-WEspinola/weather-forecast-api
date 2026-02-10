package com.guiw_espinola.weather_forecast_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GeolocationDTO(
        Double latitude,
        Double longitude
) {
}
