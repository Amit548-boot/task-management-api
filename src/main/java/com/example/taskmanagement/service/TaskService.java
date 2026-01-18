package com.example.taskmanagement.service;

import java.util.List;

import com.example.taskmanagement.Task;

public interface TaskService {
	Task create(Task task);

    Task getById(String id);

    Task update(String id, Task task);

    void delete(String id);

    List<Task> getAll();
}
