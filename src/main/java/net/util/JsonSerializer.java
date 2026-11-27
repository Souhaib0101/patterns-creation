package net.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

public class JsonSerializer<T> {
    private final ObjectWriter writer = new ObjectMapper().writerWithDefaultPrettyPrinter();

    public String toJson(T object) {
        try {
            return writer.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Could not serialize object to JSON", e);
        }
    }
}
