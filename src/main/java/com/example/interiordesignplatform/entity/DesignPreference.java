package com.example.interiordesignplatform.entity;

public class DesignPreference {

    private String roomType;
    private String style;
    private Double budget;

    public DesignPreference() {
    }

    public DesignPreference(String roomType,
                            String style,
                            Double budget) {
        this.roomType = roomType;
        this.style = style;
        this.budget = budget;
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