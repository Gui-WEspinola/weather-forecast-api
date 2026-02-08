package com.guiw_espinola.weather_forecast_service.exception;

public class ZipCodeNotFoundException extends RuntimeException {

    public ZipCodeNotFoundException() {
        super("Zip code não foi encontrado.");
    }
}
