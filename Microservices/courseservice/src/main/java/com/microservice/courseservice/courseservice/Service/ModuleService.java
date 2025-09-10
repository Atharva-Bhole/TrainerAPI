package com.microservice.courseservice.courseservice.Service;

import com.microservice.courseservice.courseservice.DTO.ModuleRequest;
import com.microservice.courseservice.courseservice.Model.Course;
import com.microservice.courseservice.courseservice.Repository.CourseRepository;
import com.microservice.courseservice.courseservice.Repository.ModuleRepository;
import org.springframework.stereotype.Service;
import com.microservice.courseservice.courseservice.Model.Module;
import java.util.List;
import java.util.UUID;

@Service
public class ModuleService {
    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;
    public ModuleService(ModuleRepository moduleRepository, CourseRepository courseRepository) {
        this.moduleRepository = moduleRepository;
        this.courseRepository = courseRepository;
    }

    public List<Module> getModulesByCourse(UUID courseId) {
        return moduleRepository.findByCourseId(courseId);
    }

    public Module addModule(UUID courseId, ModuleRequest request){
        Course course = courseRepository.findById(courseId).orElseThrow(()->new RuntimeException("Course not found"));

        Module module = new Module();
        module.setTitle(request.title());
        module.setDescription(request.description());
        module.setCourse(course);
        return moduleRepository.save(module);
    }
}
