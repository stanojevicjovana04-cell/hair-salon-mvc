package com.hairsalon.hairsalonmvc.model;

public class Hairdresser {

    private Long id;
    private String fullName;
    private String specialization;
    private int experienceYears;

    public Hairdresser() {
    }

    public Hairdresser(Long id, String fullName,
                        String specialization,
                        int experienceYears) {
        this.id = id;
        this.fullName = fullName;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }
}