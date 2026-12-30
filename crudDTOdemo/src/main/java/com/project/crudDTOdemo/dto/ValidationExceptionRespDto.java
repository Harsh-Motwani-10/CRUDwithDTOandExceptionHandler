package com.project.crudDTOdemo.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationExceptionRespDto {
    private LocalDateTime timestamp;
    private int statusCode;
    private String error;
    private String message;
    private String path;
    private Map<String, String> fieldErrors;

    public ValidationExceptionRespDto(LocalDateTime timestamp, int statusCode, String error, String message, String path, Map<String, String> fieldErrors) {
        this.timestamp = timestamp;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }
}
