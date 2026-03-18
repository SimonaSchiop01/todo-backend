package com.example.backend.persistence;

import com.example.backend.constants.TodoConstants;
import com.example.backend.exceptions.NotFoundException;
import com.example.backend.repositories.TodoRepository;
import com.example.backend.models.TodoModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TodoPersistence {
    private final TodoRepository repository;

    public TodoModel save(TodoModel model) {
        String text = model.getTitle();

        log.info("Attempting to save todo with title: {}", text);

        TodoModel savedModel = repository.save(model);

        log.info("Successfully saved todo with text: {}", text);

        return savedModel;
    }

    public List<TodoModel> findAll() {
        log.info("Fetching all the todos");
        return repository.findAll();
    }

    public Optional<TodoModel> findById(UUID id) {
        log.info("Fetching the todo by id: {}", id);
        return repository.findById(id);
    }

    public TodoModel findByIdOrThrow(UUID id) {
        log.info("Fetching or throwing todo by id: {}", id);
        return repository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(TodoConstants.NOT_FOUND_BY_ID));
    }

    public TodoModel updateById(TodoModel model) {
        UUID id = model.getId();
        String title = model.getTitle();

        log.info("Attempting to update by id todo with title: {}", title);

//        if (repository.existsByTextAndIdNot(text, id)) {
//            throw new ConflictException(TodoConstants.ALREADY_EXISTS_BY_NAME);
//        }

        TodoModel updatedModel = repository.save(model);

        log.info("Successfully update by id todo with text: {}", title);

        return updatedModel;
    }

    public void removeAll() {
        log.info("Attempt to remove all the todos");
        repository.deleteAll();
        log.info("Successfully removed all the todos");
    }

    public void removeById(UUID id) {
        log.info("Attempting to remove todo with id {}", id);
        repository.deleteById(id);
        log.info("Successfully removed todo with id {}", id);
    }

}
