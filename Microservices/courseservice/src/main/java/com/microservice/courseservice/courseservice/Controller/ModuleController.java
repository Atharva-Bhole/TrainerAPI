package com.microservice.courseservice.courseservice.Controller;

import com.microservice.courseservice.courseservice.DTO.ModuleRequest;
import com.microservice.courseservice.courseservice.Model.Module;
import com.microservice.courseservice.courseservice.Service.ModuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/courses/{courseId}/modules")
public class ModuleController {
    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping
    public ResponseEntity<List<Module>> getModules(@PathVariable("courseId") UUID courseId) {
        return ResponseEntity.ok(moduleService.getModulesByCourse(courseId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Module> addModule(@PathVariable UUID courseId,
                                            @RequestBody ModuleRequest request) {
        return ResponseEntity.ok(moduleService.addModule(courseId, request));
    }
}
