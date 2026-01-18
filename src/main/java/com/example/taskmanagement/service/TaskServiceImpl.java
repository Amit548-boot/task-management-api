package com.example.taskmanagement.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.taskmanagement.Task;
import com.example.taskmanagement.exception.TaskNotFoundException;
import com.example.taskmanagement.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {
	 private final TaskRepository repository;

	    public TaskServiceImpl(TaskRepository repository) {
	        this.repository = repository;
	    }

	    @Override
	    public Task create(Task task) {
	        if (task.getDueDate().isBefore(LocalDate.now())) {
	            throw new IllegalArgumentException("Due date must be in the future");
	        }
	        task.setId(UUID.randomUUID().toString());
	        return repository.save(task);
	    }

	    @Override
	    public Task getById(String id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new TaskNotFoundException(id));
	    }

	    @Override
	    public Task update(String id, Task updatedTask) {
	        Task existing = getById(id);

	        if (updatedTask.getTitle() != null)
	            existing.setTitle(updatedTask.getTitle());

	        if (updatedTask.getDescription() != null)
	            existing.setDescription(updatedTask.getDescription());

	        if (updatedTask.getStatus() != null)
	            existing.setStatus(updatedTask.getStatus());

	        if (updatedTask.getDueDate() != null)
	            existing.setDueDate(updatedTask.getDueDate());

	        return repository.save(existing);
	    }

	    @Override
	    public void delete(String id) {
	        getById(id);
	        repository.deleteById(id);
	    }

	    @Override
	    public List<Task> getAll() {
	        return repository.findAll()
	                .stream()
	                .sorted(Comparator.comparing(Task::getDueDate))
	                .collect(Collectors.toList());
	    }
}
