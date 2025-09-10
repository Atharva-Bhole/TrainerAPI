package com.projects.schedule.enrollmentservice.Controller;

import com.projects.schedule.enrollmentservice.DTO.BulkEnrollmentRequest;
import com.projects.schedule.enrollmentservice.DTO.EnrollmentRequest;
import com.projects.schedule.enrollmentservice.DTO.EnrollmentResponse;
import com.projects.schedule.enrollmentservice.Service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponse> enrollStudent(@RequestBody EnrollmentRequest request) {
        return ResponseEntity.ok(enrollmentService.enrollStudents(request));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<EnrollmentResponse>> bulkEnroll(@RequestBody BulkEnrollmentRequest request) {
        return ResponseEntity.ok(enrollmentService.bulkEnroll(request));
    }

    @GetMapping("/student/{studentId}/courses")
    public ResponseEntity<List<UUID>> getCoursesForStudent(@PathVariable UUID studentId) {
        return ResponseEntity.ok(enrollmentService.getCoursesForStudent(studentId));
    }
}
