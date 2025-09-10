package com.microservice.courseservice.courseservice.Service;

import com.microservice.courseservice.courseservice.DTO.CourseRequest;
import com.microservice.courseservice.courseservice.Model.Course;
import com.microservice.courseservice.courseservice.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public Course createCourse(CourseRequest request){
        Course newCourse = new Course();
        newCourse.setName(request.name());
        newCourse.setDescription(request.description());
        return courseRepository.save(newCourse);
    }

    public Course getCourseById(UUID id){
        return courseRepository.findById(id).orElse(null);
    }

    public Course updateCourse(Course course){
        return courseRepository.save(course);
    }

    public List<Course> getCourseByName(String name){
        return courseRepository.findCourseByName(name);
    }

    public void deleteCourse(UUID id){
        courseRepository.deleteCourseById(id);
    }
}
