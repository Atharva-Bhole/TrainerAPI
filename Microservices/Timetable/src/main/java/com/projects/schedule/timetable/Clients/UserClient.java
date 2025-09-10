package com.projects.schedule.timetable.Clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
public class UserClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public UserClient(RestTemplate restTemplate,
                      @Value("${services.user}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public String getTrainerName(UUID trainerId) {
        String url = baseUrl + "/trainer/" + trainerId + "/name";
        try {
            var resp = restTemplate.getForObject(url, java.util.Map.class);
            if (resp != null) {
                Object name = resp.get("name");
                if (name != null) return String.valueOf(name);
            }
            // fallback to single-string endpoint
            String s = restTemplate.getForObject(url, String.class);
            return s == null ? "Unknown Trainer" : s;
        } catch (Exception e) {
            return "Unknown Trainer";
        }
    }
}
