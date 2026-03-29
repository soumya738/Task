package com.sunny.taskservice.controller;

import com.sunny.taskservice.entity.Task;
import com.sunny.taskservice.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return service.createTask(task);
    }

    @GetMapping
    public List<Task> getTasks() {
        return service.getAllTasks();
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return service.updateTask(id, task);
    }

    @PutMapping("/{id}/assign/{userId}")
    public Task assignTask(@PathVariable Long id, @PathVariable Long userId) {
        return service.assignTask(id, userId);
    }
}