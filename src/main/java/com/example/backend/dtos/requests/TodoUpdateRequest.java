package com.example.backend.dtos.requests;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TodoUpdateRequest {
    private String title;
    private String notes;
    private boolean completed;
}
