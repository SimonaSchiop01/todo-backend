package com.example.backend.dtos.base;

import com.example.backend.enums.Severity;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponseDto<T> {
    private final T data;

    private final String message;

    private final String severity;

    protected BaseResponseDto(T data, String message, Severity severity){
        this.data = data;
        this.message = message;
        this. severity = severity.toLower();
    }
}
