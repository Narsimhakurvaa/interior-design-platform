package com.example.interiordesignplatform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "design_projects")
public class DesignProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;

    private String roomType;

    private String style;

    private Double budget;

    public DesignProject() {
    }

    public DesignProject(Long id,
                         String projectName,
                         String roomType,
                         String style,
                         Double budget) {
        this.id = id;
        this.projectName = projectName;
        this.roomType = roomType;
        this.style = style;
        this.budget = budget;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }
}