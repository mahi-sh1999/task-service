package com.task.task_service.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProjectServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    private final String PROJECT_SERVICE_URL = "http://localhost:8083/api/projects/";

    public boolean projectExists(String projectId) {

        try {
            restTemplate.getForObject(PROJECT_SERVICE_URL + projectId, Object.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}