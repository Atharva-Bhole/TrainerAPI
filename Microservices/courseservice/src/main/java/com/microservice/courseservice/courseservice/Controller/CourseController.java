package com.microservice.courseservice.courseservice.Controller;

import com.microservice.courseservice.courseservice.DTO.CourseRequest;
import com.microservice.courseservice.courseservice.Model.Course;
import com.microservice.courseservice.courseservice.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/test")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.ok("Accessible only through JWT");
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(){
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Course> createCourse(@RequestBody CourseRequest request){
        return ResponseEntity.ok(courseService.createCourse(request));
    }
}
