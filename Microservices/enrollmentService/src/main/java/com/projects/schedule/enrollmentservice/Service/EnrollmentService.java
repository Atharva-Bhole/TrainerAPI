package com.projects.schedule.enrollmentservice.Service;

import com.projects.schedule.enrollmentservice.DTO.BulkEnrollmentRequest;
import com.projects.schedule.enrollmentservice.DTO.EnrollmentRequest;
import com.projects.schedule.enrollmentservice.DTO.EnrollmentResponse;
import com.projects.schedule.enrollmentservice.Model.Enrollment;
import com.projects.schedule.enrollmentservice.Repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public EnrollmentResponse enrollStudents(EnrollmentRequest request) {
        Enrollment enrollment = new Enrollment(request.getStudentId(), request.getCourseId());
        Enrollment saved = enrollmentRepository.save(enrollment);
        return new EnrollmentResponse(saved.getId(), saved.getStudentId(), saved.getCourseId());
    }

    public List<EnrollmentResponse> bulkEnroll(BulkEnrollmentRequest request) {
        List<Enrollment> enrollments = request.getStudentIds().stream()
                .map(studentId -> new Enrollment(studentId, request.getCourseId()))
                .collect(Collectors.toList());

        List<Enrollment> savedEnrollments = enrollmentRepository.saveAll(enrollments);
        return savedEnrollments.stream()
                .map(e -> new EnrollmentResponse(e.getId(), e.getStudentId(), e.getCourseId()))
                .collect(Collectors.toList());
    }

    public List<UUID> getCoursesForStudent(UUID studentId) {
        return enrollmentRepository.findByStudentId(studentId)
                .stream()
                .map(Enrollment::getCourseId)
                .collect(Collectors.toList());
    }
}
