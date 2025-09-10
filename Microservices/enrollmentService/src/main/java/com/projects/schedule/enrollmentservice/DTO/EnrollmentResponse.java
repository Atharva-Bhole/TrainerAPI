package com.projects.schedule.enrollmentservice.DTO;

import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class EnrollmentResponse {
    private UUID id;
    private UUID studentId;
    private UUID courseId;
}
