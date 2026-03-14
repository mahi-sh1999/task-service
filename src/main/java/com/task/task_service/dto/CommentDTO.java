package com.task.task_service.dto;

import java.time.LocalDateTime;

public class CommentDTO {

    private String userId;
    private String message;
    private LocalDateTime createdAt;

    public CommentDTO(){}

    public CommentDTO(String userId,String message,LocalDateTime createdAt){
        this.userId=userId;
        this.message=message;
        this.createdAt=createdAt;
    }

    public String getUserId(){ return userId; }

    public void setUserId(String userId){ this.userId=userId; }

    public String getMessage(){ return message; }

    public void setMessage(String message){ this.message=message; }

    public LocalDateTime getCreatedAt(){ return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt){ this.createdAt=createdAt; }

}