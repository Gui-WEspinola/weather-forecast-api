package com.guiw_espinola.weather_forecast_service.integration.client.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GeolocationResponse(
        @JsonProperty("lat") Double latitude,
        @JsonProperty("lon") Double longitude
) {}
