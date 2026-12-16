package com.example.quicknote_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.quicknote_api.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}