package com.hairsalon.hairsalonmvc.model;

public class ServiceModel {

    private Long id;
    private String serviceName;
    private double price;
    private int durationMinutes;

    public ServiceModel() {
    }

    public ServiceModel(Long id,
                        String serviceName,
                        double price,
                        int durationMinutes) {
        this.id = id;
        this.serviceName = serviceName;
        this.price = price;
        this.durationMinutes = durationMinutes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
}