package com.hairsalon.hairsalonmvc.controller;

import com.hairsalon.hairsalonmvc.model.Appointment;
import com.hairsalon.hairsalonmvc.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/appointments")
    public String appointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "appointments";
    }

    @GetMapping("/appointments/new")
    public String newAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "new-appointment";
    }

    @PostMapping("/appointments")
    public String saveAppointment(@Valid @ModelAttribute Appointment appointment,
                                  BindingResult result) {
        if (result.hasErrors()) {
            return "new-appointment";
        }

        appointmentService.addAppointment(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/appointments/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return "redirect:/appointments";
    }

    @GetMapping("/appointments/edit/{id}")
    public String editAppointmentForm(@PathVariable Long id, Model model) {
        model.addAttribute("appointment", appointmentService.getAppointmentById(id));
        return "edit-appointment";
    }

    @PostMapping("/appointments/update")
    public String updateAppointment(@Valid @ModelAttribute Appointment appointment,
                                    BindingResult result) {
        if (result.hasErrors()) {
            return "edit-appointment";
        }

        appointmentService.updateAppointment(appointment);
        return "redirect:/appointments";
    }
}