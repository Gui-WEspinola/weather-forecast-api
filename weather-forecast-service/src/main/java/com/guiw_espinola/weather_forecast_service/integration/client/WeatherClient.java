package com.guiw_espinola.weather_forecast_service.integration.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "opentest", url = "")
public interface WeatherClient {
}


