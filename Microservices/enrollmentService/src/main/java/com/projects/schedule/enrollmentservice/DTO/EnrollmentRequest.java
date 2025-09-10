package com.projects.schedule.enrollmentservice.DTO;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EnrollmentRequest {
    private UUID studentId;
    private UUID courseId;
}
