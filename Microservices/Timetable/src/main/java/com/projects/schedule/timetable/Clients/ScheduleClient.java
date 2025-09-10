package com.projects.schedule.timetable.Clients;

import com.projects.schedule.timetable.DTO.ScheduleSlotDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class ScheduleClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    public ScheduleClient(RestTemplate restTemplate,
                          @Value("${services.schedule}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    /**
     * Ask schedule service for slots that belong to a list of courseIds.
     * This assumes the schedule-service exposes an endpoint to query slots by courses.
     * If not available, we can fetch a full schedule and filter locally.
     */
    public List<ScheduleSlotDTO> findSlotsByCourseIds(List<Long> courseIds) {
        String url = baseUrl + "/slots/by-courses"; // expected endpoint, implement server-side accordingly
        HttpEntity<List<Long>> entity = new HttpEntity<>(courseIds);
        ResponseEntity<List<ScheduleSlotDTO>> resp = restTemplate.exchange(
                url, HttpMethod.POST, entity, new ParameterizedTypeReference<>() {}
        );
        return resp.getBody();
    }
}
