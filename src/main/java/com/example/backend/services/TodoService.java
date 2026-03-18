package com.example.backend.services;

import com.example.backend.dtos.requests.TodoCreateRequest;
import com.example.backend.dtos.requests.TodoUpdateRequest;
import com.example.backend.dtos.responses.TodoSummaryResponse;
import com.example.backend.mappers.TodoMapper;
import com.example.backend.models.TodoModel;
import com.example.backend.persistence.TodoPersistence;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoMapper mapper;
    private final TodoPersistence persistence;

    @Transactional
    public TodoSummaryResponse create(TodoCreateRequest request) {
        String title = request.getTitle();

        log.info("Attempting to create todo with title: {}", title);

        TodoModel model = mapper.toModel(request);

        TodoModel savedModel = persistence.save(model);

        log.info("Successfully created todo with title: {}", title);

        return mapper.toSummary(savedModel);
    }

    @Transactional(readOnly = true)
    public List<TodoSummaryResponse> getAll() {
        log.info("Getting all todos");
        return persistence
                .findAll()
                .stream()
                .map(mapper::toSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public TodoSummaryResponse getById(UUID id) {
        log.info("Getting todo with id {}", id);
        TodoModel todoModel = persistence.findByIdOrThrow(id);
        return mapper.toSummary(todoModel);
    }

    @Transactional(readOnly = true)
    public TodoModel getModelById(UUID id) {
        log.info("Getting todo with id {}", id);
        return persistence.findByIdOrThrow(id);
    }

    @Transactional
    public void deleteAll() {
        log.info("Attempting to delete all the todos");
        persistence.removeAll();
        log.info("Successfully deleted all the todos");
    }

    @Transactional
    public void deleteById(UUID id) {
        log.info("Attempting to delete the todo with id {}", id);
        persistence.removeById(id);
        log.info("Successfully deleted the todo with id {}", id);
    }

    @Transactional
    public TodoSummaryResponse updateById(UUID id, TodoUpdateRequest request) {
        log.info("Attempting to update by id the todo with id {}", id);

        System.out.println("request: " + request);

        TodoModel model = persistence.findByIdOrThrow(id);

        model.setTitle(request.getTitle());
        model.setNotes(request.getNotes());
        model.setCompleted(request.isCompleted());

        TodoModel updatedModel = persistence.updateById(model);

        log.info("Successfully updated by id the todo with id {}", id);

        return mapper.toSummary(updatedModel);
    }

}
