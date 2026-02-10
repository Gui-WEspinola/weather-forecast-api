package com.guiw_espinola.weather_forecast_service.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_ABSENT)
public class CurrentWeatherForecastResponse {
    @JsonProperty("zip-code")private String zipCode;
    @JsonProperty("date")private String date;
    @JsonProperty("min-temperature")private String minTemperature;
    @JsonProperty("max-temperature") private String maxTemperature;
    private String precipitation;
    @JsonProperty("uv-index") private String UVIndex;
    @JsonProperty("retrieved-from-cache") private Boolean isRetrievedFromCache = false;

    public CurrentWeatherForecastResponse(String zipCode) {
        this.zipCode = zipCode;
    }
}
