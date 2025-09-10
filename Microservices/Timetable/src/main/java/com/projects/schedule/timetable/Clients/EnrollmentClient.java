package com.projects.schedule.timetable.Clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class EnrollmentClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public EnrollmentClient(RestTemplate restTemplate,
                             @Value("${services.enrollment}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<Long> getStudentCourses(Long studentId) {
        String url = baseUrl + "/student/" + studentId + "/courses";
        Long[] arr = restTemplate.getForObject(url, Long[].class);
        return arr == null ? List.of() : Arrays.asList(arr);
    }
}
