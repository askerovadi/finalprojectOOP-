
package com.example.demo.controller;

import com.example.demo.model.Appointment;
import com.example.demo.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/appointments")
public class AppointmentWebController {

    private final AppointmentService appointmentService;

    // Constructor Dependency Injection
    public AppointmentWebController(
            AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Display all appointments
    @GetMapping
    public String showAppointmentList(Model model) {

        model.addAttribute(
                "appointments",
                appointmentService.getAllAppointments()
        );

        return "appointments";
    }

    // Open the form for adding a new appointment
    @GetMapping("/new")
    public String showAddForm(Model model) {

        model.addAttribute(
                "appointment",
                new Appointment()
        );

        return "add-appointment";
    }

    // Save a new appointment
    @PostMapping("/save")
    public String saveAppointment(
            @ModelAttribute Appointment appointment) {

        appointmentService.addAppointment(appointment);

        return "redirect:/ui/appointments";
    }

    // Open the edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable("id") int id,
            Model model) {

        model.addAttribute(
                "appointment",
                appointmentService.getAppointmentById(id)
        );

        return "edit-appointment";
    }

    // Update an existing appointment
    @PostMapping("/update/{id}")
    public String updateAppointment(
            @PathVariable("id") int id,
            @ModelAttribute Appointment appointment) {

        appointmentService.updateAppointment(id, appointment);

        return "redirect:/ui/appointments";
    }

    // Delete an appointment
    @PostMapping("/delete/{id}")
    public String deleteAppointment(
            @PathVariable("id") int id) {

        appointmentService.deleteAppointment(id);

        return "redirect:/ui/appointments";
    }
}
