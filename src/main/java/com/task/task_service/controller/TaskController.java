package com.task.task_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.task.task_service.dto.AssignTaskDTO;
import com.task.task_service.dto.CommentDTO;
import com.task.task_service.dto.StatusDTO;
import com.task.task_service.dto.TaskDTO;
import com.task.task_service.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    // CREATE TASK
    @PostMapping
    public TaskDTO createTask(@Valid @RequestBody TaskDTO dto) {
        return service.createTask(dto);
    }

    // GET TASK BY ID
    @GetMapping("/{id}")
    public TaskDTO getTaskById(@PathVariable String id) {
        return service.getTaskById(id);
    }

    // GET TASKS BY PROJECT
    @GetMapping("/project/{projectId}")
    public List<TaskDTO> getTasksByProject(@PathVariable String projectId) {
        return service.getTasksByProject(projectId);
    }

    // UPDATE TASK
    @PutMapping("/{id}")
    public TaskDTO updateTask(@PathVariable String id,
                              @Valid @RequestBody TaskDTO dto) {
        return service.updateTask(id, dto);
    }

    // DELETE TASK
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        service.deleteTask(id);
    }

    // ASSIGN TASK
    @PutMapping("/{id}/assign")
    public TaskDTO assignTask(@PathVariable String id,
                              @RequestBody AssignTaskDTO dto) {
        return service.assignTask(id, dto);
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public TaskDTO updateStatus(@PathVariable String id,
                                @RequestBody StatusDTO dto) {
        return service.updateStatus(id, dto);
    }

    // ADD COMMENT
    @PostMapping("/{id}/comments")
    public TaskDTO addComment(@PathVariable String id,
                              @RequestBody CommentDTO dto) {
        return service.addComment(id, dto);
    }

}