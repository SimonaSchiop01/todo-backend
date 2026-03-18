package com.example.backend.controllers;

import com.example.backend.constants.TodoConstants;
import com.example.backend.dtos.base.ApiResponse;
import com.example.backend.dtos.requests.TodoCreateRequest;
import com.example.backend.dtos.requests.TodoUpdateRequest;
import com.example.backend.dtos.responses.TodoSummaryResponse;
import com.example.backend.services.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService service;

    @PostMapping
    public ResponseEntity<ApiResponse<TodoSummaryResponse>> create(
            @RequestBody TodoCreateRequest request
    ) {
        TodoSummaryResponse data = service.create(request);
        ApiResponse<TodoSummaryResponse> response = ApiResponse.success(data, TodoConstants.CREATE_SUCCESS);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TodoSummaryResponse>>> getAll() {
        List<TodoSummaryResponse> data = service.getAll();
        ApiResponse<List<TodoSummaryResponse>> response = ApiResponse.success(data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TodoSummaryResponse>> getById(@PathVariable UUID id) {
        TodoSummaryResponse data = service.getById(id);
        ApiResponse<TodoSummaryResponse> response = ApiResponse.success(data);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        service.deleteAll();
        ApiResponse<Void> response = ApiResponse.success(TodoConstants.DELETE_ALL_SUCCESS);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable UUID id) {
        service.deleteById(id);
        ApiResponse<Void> response = ApiResponse.success(TodoConstants.DELETE_SUCCESS);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TodoSummaryResponse>> updateById(
        @PathVariable UUID id,
        @RequestBody TodoUpdateRequest request
    ) {
        TodoSummaryResponse data = service.updateById(id, request);
        ApiResponse<TodoSummaryResponse> response = ApiResponse.success(data, TodoConstants.UPDATE_SUCCESS);
        return ResponseEntity.ok(response);
    }
}