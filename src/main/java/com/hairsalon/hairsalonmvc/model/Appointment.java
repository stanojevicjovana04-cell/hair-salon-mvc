package com.hairsalon.hairsalonmvc.model;

import jakarta.validation.constraints.NotBlank;

public class Appointment {

    private Long id;

    @NotBlank(message = "Ime klijenta je obavezno")
    private String clientName;

    @NotBlank(message = "Telefon je obavezan")
    private String phoneNumber;

    @NotBlank(message = "Usluga je obavezna")
    private String serviceName;

    @NotBlank(message = "Frizer je obavezan")
    private String hairdresserName;

    @NotBlank(message = "Datum je obavezan")
    private String date;

    @NotBlank(message = "Vreme je obavezno")
    private String time;

    public Appointment() {}

    public Appointment(Long id, String clientName, String phoneNumber, String serviceName,
                       String hairdresserName, String date, String time) {
        this.id = id;
        this.clientName = clientName;
        this.phoneNumber = phoneNumber;
        this.serviceName = serviceName;
        this.hairdresserName = hairdresserName;
        this.date = date;
        this.time = time;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getHairdresserName() { return hairdresserName; }
    public void setHairdresserName(String hairdresserName) { this.hairdresserName = hairdresserName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}