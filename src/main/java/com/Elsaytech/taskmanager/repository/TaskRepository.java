package com.Elsaytech.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Elsaytech.taskmanager.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {}
