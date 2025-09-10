package com.projects.schedule.timetable.Clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
public class CourseClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public CourseClient(RestTemplate restTemplate,
                        @Value("${services.course}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public String getCourseName(UUID courseId) {
        String url = baseUrl + "/" + courseId;
        // expecting Course object -- map to a simple map or DTO. For brevity, assume service returns { id,name,... }
        var map = restTemplate.getForObject(url, java.util.Map.class);
        return map == null ? "Unknown Course" : String.valueOf(map.get("name"));
    }

    public String getModuleName(UUID courseId, UUID moduleId) {
        String url = baseUrl + "/" + courseId + "/modules/" + moduleId;
        var module = restTemplate.getForObject(url, java.util.Map.class);
        return module == null ? "Unknown Module" : String.valueOf(module.get("title"));
    }
}
