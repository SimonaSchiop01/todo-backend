package com.example.backend.repositories;

import com.example.backend.models.TodoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TodoRepository extends JpaRepository<TodoModel, UUID> {

}
