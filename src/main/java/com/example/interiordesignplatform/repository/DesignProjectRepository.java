package com.example.interiordesignplatform.repository;

import com.example.interiordesignplatform.entity.DesignProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesignProjectRepository
        extends JpaRepository<DesignProject, Long> {
}