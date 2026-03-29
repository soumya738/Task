package com.sunny.taskservice.service;

import com.sunny.taskservice.entity.Task;
import com.sunny.taskservice.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public Task createTask(Task task) {
        task.setStatus("PENDING");
        return repo.save(task);
    }

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = repo.findById(id).orElseThrow();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        return repo.save(task);
    }

    public Task assignTask(Long id, Long userId) {
        Task task = repo.findById(id).orElseThrow();
        task.setUserId(userId);
        return repo.save(task);
    }
}