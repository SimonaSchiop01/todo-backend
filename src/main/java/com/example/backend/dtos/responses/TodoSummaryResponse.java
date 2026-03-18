package com.example.backend.dtos.responses;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@ToString
public class TodoSummaryResponse {
    private UUID id;
    private String title;
    private String notes;
    private boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
