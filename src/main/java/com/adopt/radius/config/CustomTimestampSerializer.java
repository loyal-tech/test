package com.adopt.radius.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CustomTimestampSerializer extends JsonSerializer<Timestamp> {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void serialize(Timestamp value, JsonGenerator gen, SerializerProvider serializers)
            throws IOException {
        if (value != null) {
            LocalDateTime ldt = value.toLocalDateTime();
            gen.writeString(ldt.format(formatter));
        } else {
            gen.writeNull();
        }
    }
}
