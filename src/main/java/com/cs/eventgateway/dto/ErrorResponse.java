package com.cs.eventgateway.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        int statusCode,
        String statusMessage,
        String timestamp,
        Map<String, String> errors
) {
    public ErrorResponse(int statusCode, String statusMessage) {
        this(statusCode, statusMessage, Instant.now().toString(), null);
    }

    public ErrorResponse(int statusCode, String statusMessage, Map<String, String> errors) {
        this(statusCode, statusMessage, Instant.now().toString(), errors);
    }
}
