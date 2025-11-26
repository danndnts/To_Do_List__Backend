package com.todo.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todo.backend.model.ToDo;

public interface ToDoRepository extends JpaRepository<ToDo, Long> {

}

