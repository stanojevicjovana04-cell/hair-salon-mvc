package com.hairsalon.hairsalonmvc.model;

public class Salon {

    private Long id;
    private String salonName;
    private String address;
    private String workingHours;

    public Salon() {
    }

    public Salon(Long id,
                  String salonName,
                  String address,
                  String workingHours) {
        this.id = id;
        this.salonName = salonName;
        this.address = address;
        this.workingHours = workingHours;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSalonName() {
        return salonName;
    }

    public void setSalonName(String salonName) {
        this.salonName = salonName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(String workingHours) {
        this.workingHours = workingHours;
    }
}