package com.eiker.common.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Utility class for JSON serialization and deserialization backed by Jackson.
 * A single shared {@link ObjectMapper} is created with Java-time support enabled.
 */
@Slf4j
@UtilityClass
public class JsonUtil {

    /** Shared ObjectMapper instance; thread-safe after construction. */
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    /**
     * Serialize an object to a JSON string.
     *
     * @param obj object to serialize; may be {@code null}
     * @return JSON string representation
     * @throws RuntimeException if serialization fails
     */
    public static String toJson(Object obj) {
        try {
            return MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize object to JSON", e);
            throw new RuntimeException("JSON serialization failed", e);
        }
    }

    /**
     * Deserialize a JSON string to an object of the specified type.
     *
     * @param json  JSON string; must not be {@code null}
     * @param clazz target type class
     * @param <T>   target type
     * @return deserialized object
     * @throws RuntimeException if deserialization fails
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return MAPPER.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            log.error("Failed to deserialize JSON to {}", clazz.getSimpleName(), e);
            throw new RuntimeException("JSON deserialization failed", e);
        }
    }

    /**
     * Deserialize a JSON array string to a {@link List} of the specified element type.
     *
     * @param json         JSON array string; must not be {@code null}
     * @param elementClass element type class
     * @param <T>          element type
     * @return list of deserialized elements
     * @throws RuntimeException if deserialization fails
     */
    public static <T> List<T> fromJsonList(String json, Class<T> elementClass) {
        try {
            return MAPPER.readValue(json,
                    MAPPER.getTypeFactory().constructCollectionType(List.class, elementClass));
        } catch (JsonProcessingException e) {
            log.error("Failed to deserialize JSON array to List<{}>", elementClass.getSimpleName(), e);
            throw new RuntimeException("JSON list deserialization failed", e);
        }
    }

    /**
     * Convert an arbitrary object to another type via JSON round-trip.
     * Useful for converting between compatible POJO types (e.g., Map to DTO).
     *
     * @param obj   source object
     * @param clazz target type class
     * @param <T>   target type
     * @return converted object
     * @throws RuntimeException if conversion fails
     */
    public static <T> T convert(Object obj, Class<T> clazz) {
        return MAPPER.convertValue(obj, clazz);
    }
}
