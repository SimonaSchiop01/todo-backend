package com.example.backend.mappers;

import com.example.backend.dtos.requests.TodoCreateRequest;
import com.example.backend.dtos.responses.TodoSummaryResponse;
import com.example.backend.models.TodoModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface TodoMapper {
    @Mapping(target="id", ignore = true)
    @Mapping(target="createdAt", ignore = true)
    @Mapping(target="updatedAt", ignore = true)
    TodoModel toModel(TodoCreateRequest todoCreateRequest);

    TodoSummaryResponse toSummary(TodoModel todoModel);
}
