package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.entity.DesignProject;
import com.example.interiordesignplatform.repository.DesignProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesignProjectService {

    private final DesignProjectRepository repository;

    public DesignProjectService(
            DesignProjectRepository repository) {
        this.repository = repository;
    }

    public DesignProject saveProject(
            DesignProject project) {

        return repository.save(project);
    }

    public List<DesignProject> getAllProjects() {
        return repository.findAll();
    }

    public DesignProject getProjectById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteProject(Long id) {
        repository.deleteById(id);
    }
}