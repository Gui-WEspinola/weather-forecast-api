package com.guiw_espinola.weather_forecast_service.exception;

public class ZipCodeNotFoundException extends RuntimeException {

    public ZipCodeNotFoundException() {
        super("Zipcode not found.");
    }
}
