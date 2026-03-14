package com.task.task_service.dto;

public class AssignTaskDTO {

    private String userId;

    public AssignTaskDTO(){}

    public AssignTaskDTO(String userId){
        this.userId=userId;
    }

    public String getUserId(){
        return userId;
    }

    public void setUserId(String userId){
        this.userId=userId;
    }
}