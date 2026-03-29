package com.sunny.taskservice.entity;

import jakarta.persistence.*;

@Entity
public class Task {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;

    private String name;
    private String description;
    private String status;
    private Long user;
}