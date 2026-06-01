package com.hairsalon.hairsalonmvc.service;

import com.hairsalon.hairsalonmvc.model.Appointment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();
    private Long nextId = 1L;

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    public void addAppointment(Appointment appointment) {
        appointment.setId(nextId++);
        appointments.add(appointment);
    }

    public void deleteAppointment(Long id) {
        appointments.removeIf(appointment -> appointment.getId().equals(id));
    }

    public Appointment getAppointmentById(Long id) {
        return appointments.stream()
                .filter(appointment -> appointment.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateAppointment(Appointment updatedAppointment) {
        Appointment existingAppointment = getAppointmentById(updatedAppointment.getId());

        if (existingAppointment != null) {
            existingAppointment.setClientName(updatedAppointment.getClientName());
            existingAppointment.setPhoneNumber(updatedAppointment.getPhoneNumber());
            existingAppointment.setServiceName(updatedAppointment.getServiceName());
            existingAppointment.setHairdresserName(updatedAppointment.getHairdresserName());
            existingAppointment.setDate(updatedAppointment.getDate());
            existingAppointment.setTime(updatedAppointment.getTime());
        }
    }
}