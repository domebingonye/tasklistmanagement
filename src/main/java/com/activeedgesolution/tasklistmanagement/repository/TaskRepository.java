package com.activeedgesolution.tasklistmanagement.repository;

import com.activeedgesolution.tasklistmanagement.model.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface TaskRepository extends JpaRepository<TaskEntity, Long>, QuerydslPredicateExecutor<TaskEntity> {
}
