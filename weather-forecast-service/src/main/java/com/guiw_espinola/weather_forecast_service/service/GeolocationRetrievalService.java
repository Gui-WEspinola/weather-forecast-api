package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.exception.ZipCodeNotFoundException;
import com.guiw_espinola.weather_forecast_service.integration.client.NominatimClient;
import com.guiw_espinola.weather_forecast_service.integration.client.response.GeolocationResponse;
import org.springframework.stereotype.Service;

@Service
public class GeolocationRetrievalService {

    private final NominatimClient nominatimClient;

    public GeolocationRetrievalService(NominatimClient nominatimClient) {
        this.nominatimClient = nominatimClient;
    }

    public GeolocationResponse getGeolocation(String zipCode) {
        var results = nominatimClient.search(zipCode,"US", "json", 1, "MinhaAppClima/1.0");
        if (results.isEmpty()) {
            throw new ZipCodeNotFoundException();
        }
        return results.getFirst();
    }
}
