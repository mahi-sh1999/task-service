package com.task.task_service.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;

public class TaskDTO {

    private String id;

    @NotBlank
    private String projectId;

    @NotBlank
    private String title;

    private String description;

    private String priority;

    private LocalDate dueDate;

    private String assignedTo;

    private String status;

    private List<CommentDTO> comments = new ArrayList<>(); // initialize to empty list

    private LocalDateTime createdAt;

    public TaskDTO() {
        // ensure comments list is never null
        this.comments = new ArrayList<>();
    }

    public TaskDTO(String id, String projectId, String title, String description,
                   String priority, LocalDate dueDate, String assignedTo,
                   String status, List<CommentDTO> comments, LocalDateTime createdAt) {

        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.assignedTo = assignedTo;
        this.status = status;
        // avoid null assignment
        this.comments = (comments != null) ? comments : new ArrayList<>();
        this.createdAt = createdAt;
    }

    // Getters & Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<CommentDTO> getComments() {
        return comments;
    }

    public void setComments(List<CommentDTO> comments) {
        // avoid null assignment
        this.comments = (comments != null) ? comments : new ArrayList<>();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}