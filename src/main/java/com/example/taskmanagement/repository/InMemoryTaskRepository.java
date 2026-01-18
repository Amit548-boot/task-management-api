package com.example.taskmanagement.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.taskmanagement.Task;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

	 private final Map<String, Task> store = new ConcurrentHashMap<>();

	    @Override
	    public Task save(Task task) {
	        store.put(task.getId(), task);
	        return task;
	    }

	    @Override
	    public Optional<Task> findById(String id) {
	        return Optional.ofNullable(store.get(id));
	    }

	    @Override
	    public List<Task> findAll() {
	        return new ArrayList<>(store.values());
	    }

	    @Override
	    public void deleteById(String id) {
	        store.remove(id);
	    }
}
