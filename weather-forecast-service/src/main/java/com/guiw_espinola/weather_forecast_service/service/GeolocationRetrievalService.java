package com.guiw_espinola.weather_forecast_service.service;

import com.guiw_espinola.weather_forecast_service.exception.ZipCodeNotFoundException;
import com.guiw_espinola.weather_forecast_service.integration.client.NominatimClient;
import com.guiw_espinola.weather_forecast_service.integration.client.response.NominatimResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class GeolocationRetrievalService {

    private final NominatimClient nominatimClient;

    public GeolocationRetrievalService(NominatimClient nominatimClient) {
        this.nominatimClient = nominatimClient;
    }

    public List<NominatimResponse> getGeolocation(String zipCode) {
        try {
            return nominatimClient.search(zipCode,"US", "json", 1);
        } catch (NoSuchElementException e) {
            throw new ZipCodeNotFoundException();
        }
    }
}
