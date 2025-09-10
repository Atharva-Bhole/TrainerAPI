package com.microservice.courseservice.courseservice.Repository;

import com.microservice.courseservice.courseservice.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CourseRepository extends JpaRepository<Course, UUID> {
    List<Course> findCourseByName(String name);
    public void deleteCourseById(UUID id);
}
