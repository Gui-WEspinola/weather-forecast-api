package com.guiw_espinola.weather_forecast_service.integration.client;

import com.guiw_espinola.weather_forecast_service.integration.client.response.DailyWeatherResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "open-meteo", url = "https://api.open-meteo.com/v1")
public interface WeatherClient {

    @GetMapping("/forecast?daily=temperature_2m_max,temperature_2m_min,uv_index_max,sunrise,precipitation_sum&timezone=GMT")
    DailyWeatherResponse retrieveDailyWeather(
            @RequestParam("latitude") String latitude,
            @RequestParam("longitude") String longitude
    );
}


