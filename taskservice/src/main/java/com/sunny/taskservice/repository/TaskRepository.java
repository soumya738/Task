package com.sunny.taskservice.repository;


import com.sunny.taskservice.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public class TaskRepository extends JpaRepository<Task, Long> {
    
}
