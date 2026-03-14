package com.task.task_service.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    private final String USER_SERVICE_URL = "http://localhost:8082/api/users/";

    public boolean userExists(String userId) {

        try {
            restTemplate.getForObject(USER_SERVICE_URL + userId, Object.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}