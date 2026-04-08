package com.itheima.pinda.algorithm;

public class DriverData {

    private Long id;
    private String skillLevel;
    private String currentLocation;
    private Integer workingHours;
    private Integer maxWorkingHours;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public Integer getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(Integer workingHours) {
        this.workingHours = workingHours;
    }

    public Integer getMaxWorkingHours() {
        return maxWorkingHours;
    }

    public void setMaxWorkingHours(Integer maxWorkingHours) {
        this.maxWorkingHours = maxWorkingHours;
    }
}
