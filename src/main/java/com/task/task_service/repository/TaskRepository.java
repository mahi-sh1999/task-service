package com.task.task_service.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.task.task_service.model.Task;

public interface TaskRepository extends MongoRepository<Task,String>{

    List<Task> findByProjectId(String projectId);

    List<Task> findByAssignedTo(String userId);

}