package com.example.backend.dtos.base;

import com.example.backend.enums.Severity;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(T data, String message, String severity) {
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(data, message, Severity.SUCCESS.toLower());
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(data, null, Severity.SUCCESS.toLower());
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(null, message, Severity.SUCCESS.toLower());
    }

    public static <T> ApiResponse<T> error(String message, Severity severity) {
        return new ApiResponse<>(null, message, severity.toLower());
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(null, message, Severity.ERROR.toLower());
    }

    public static <T> ApiResponse<T> warning(String message) {
        return new ApiResponse<>(null, message, Severity.WARNING.toLower());
    }

    public static <T> ApiResponse<T> info(String message) {
        return new ApiResponse<>(null, message, Severity.INFO.toLower());
    }
}