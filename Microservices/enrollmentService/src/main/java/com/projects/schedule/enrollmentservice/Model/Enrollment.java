package com.projects.schedule.enrollmentservice.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Data
@Getter
@Setter
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private UUID studentId;
    private UUID courseId;

    public Enrollment(){}
    public Enrollment(UUID studentId, UUID courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }
}
