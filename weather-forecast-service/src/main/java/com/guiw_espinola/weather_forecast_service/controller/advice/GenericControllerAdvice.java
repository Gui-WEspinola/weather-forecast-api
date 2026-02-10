package com.guiw_espinola.weather_forecast_service.controller.advice;

import com.guiw_espinola.weather_forecast_service.exception.ZipCodeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GenericControllerAdvice {
    @ExceptionHandler(ZipCodeNotFoundException.class)
    public ResponseEntity<String> handleZipCodeNotFoundException(
            ZipCodeNotFoundException exception
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }
}
