package com.example.taskmanagement.repository;

import java.util.List;
import java.util.Optional;

import com.example.taskmanagement.Task;

public interface TaskRepository {
	Task save(Task task);

    Optional<Task> findById(String id);

    List<Task> findAll();

    void deleteById(String id);
}
