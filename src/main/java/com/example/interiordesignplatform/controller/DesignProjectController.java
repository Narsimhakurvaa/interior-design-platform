package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.entity.DesignProject;
import com.example.interiordesignplatform.service.DesignProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class DesignProjectController {

    private final DesignProjectService service;

    public DesignProjectController(
            DesignProjectService service) {
        this.service = service;
    }

    @PostMapping
    public DesignProject createProject(
            @RequestBody DesignProject project) {

        return service.saveProject(project);
    }

    @GetMapping
    public List<DesignProject> getAllProjects() {

        return service.getAllProjects();
    }

    @GetMapping("/{id}")
    public DesignProject getProjectById(
            @PathVariable Long id) {

        return service.getProjectById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(
            @PathVariable Long id) {

        service.deleteProject(id);

        return "Project Deleted Successfully";
    }
}