package com.guiw_espinola.weather_forecast_service.integration.client;

import com.guiw_espinola.weather_forecast_service.integration.client.response.GeolocationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "nominatim", url = "https://nominatim.openstreetmap.org")
public interface NominatimClient {

    @GetMapping("/search")
    List<GeolocationResponse> search(
            @RequestParam("postalcode") String zipCode,
            @RequestParam("country") String country,
            @RequestParam("format") String format,
            @RequestParam("limit") Integer limit,
            @RequestHeader("User-Agent") String userAgent
    );
}
