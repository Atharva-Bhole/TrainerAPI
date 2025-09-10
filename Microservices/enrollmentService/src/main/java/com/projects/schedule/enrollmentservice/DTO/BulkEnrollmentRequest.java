package com.projects.schedule.enrollmentservice.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Data
@Getter
@Setter
public class BulkEnrollmentRequest {
    private UUID courseId;
    private List<UUID> studentIds;
}
