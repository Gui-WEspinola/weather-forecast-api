package com.guiw_espinola.weather_forecast_service.integration.client.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record NominatimResponse(
        @JsonProperty("lat") double latitude,
        @JsonProperty("lon") double longitude
) {}
