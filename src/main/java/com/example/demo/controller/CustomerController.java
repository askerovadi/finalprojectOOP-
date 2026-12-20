package com.example.demo.controller;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.SlotAlreadyBookedException;
import com.example.demo.service.AppointmentService;
import com.example.demo.service.ServiceCatalogService;
import com.example.demo.service.SpecialistService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class CustomerController {
    private final AppointmentService appointmentService;
    private final SpecialistService specialistService;
    private final ServiceCatalogService catalogService;

    public CustomerController(AppointmentService appointmentService,
                              SpecialistService specialistService,
                              ServiceCatalogService catalogService) {
        this.appointmentService = appointmentService;
        this.specialistService = specialistService;
        this.catalogService = catalogService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("services", catalogService.findAll());
        model.addAttribute("specialists", specialistService.findAll());
        return "index";
    }

    @GetMapping("/book")
    public String bookPage(@RequestParam(required = false) Integer specialistId, Model model) {
        model.addAttribute("specialists", specialistService.findAll());
        if (specialistId != null) {
            model.addAttribute("specialist", specialistService.getById(specialistId));
        }
        return "book";
    }

    @PostMapping("/book")
    public String book(@RequestParam String clientName,
                       @RequestParam String phone,
                       @RequestParam int specialistId,
                       @RequestParam int serviceId,
                       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                       @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime time,
                       RedirectAttributes ra) {
        try {
            appointmentService.book(clientName, phone, specialistId, serviceId, date, time);
            ra.addFlashAttribute("message", "Appointment booked!");
            ra.addAttribute("phone", phone);
            return "redirect:/my-appointments";
        } catch (InvalidDataException | SlotAlreadyBookedException | ResourceNotFoundException e) {
            ra.addFlashAttribute("error", e.getMessage());
            ra.addAttribute("specialistId", specialistId);
            return "redirect:/book";
        }
    }

    @GetMapping("/my-appointments")
    public String myAppointments(@RequestParam(required = false) String phone, Model model) {
        model.addAttribute("phone", phone);
        if (phone != null && !phone.isBlank()) {
            model.addAttribute("appointments", appointmentService.findByClientPhone(phone));
        }
        return "my-appointments";
    }

    @PostMapping("/my-appointments/{id}/cancel")
    public String cancel(@PathVariable int id, @RequestParam String phone, RedirectAttributes ra) {
        try {
            appointmentService.cancelByClient(id, phone);
            ra.addFlashAttribute("message", "Appointment cancelled");
        } catch (InvalidDataException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        ra.addAttribute("phone", phone);
        return "redirect:/my-appointments";
    }
}