package com.guiw_espinola.weather_forecast_service.utils;

import java.util.HashMap;
import java.util.Map;

import static java.util.Arrays.stream;

public final class RecordUtils {
    private RecordUtils() {}

    public static <T> Map<String, T> toMap(Object record) {
        if (record == null) return new HashMap<>();

        if (!record.getClass().isRecord()) {
            throw new IllegalArgumentException("Object is not a record: " + record.getClass().getName());
        }

        Map<String, T> map = new HashMap<>();
        stream(
            record
                .getClass()
                .getRecordComponents())
            .toList()
            .forEach(
                recordComponent -> {
                    try {
                        @SuppressWarnings("unchecked")
                        T retrievedComponent = (T) recordComponent.getAccessor().invoke(record);

                        map.put(recordComponent.getName(), retrievedComponent);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    });
        return map;
    }
}
