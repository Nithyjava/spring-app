package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRep extends JpaRepository<com.example.demo.models.ToDo,Integer> {
}
