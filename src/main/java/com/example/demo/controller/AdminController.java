package com.example.demo.controller;

import com.example.demo.model.BeautyService;
import com.example.demo.model.Specialist;
import com.example.demo.service.AppointmentService;
import com.example.demo.service.ServiceCatalogService;
import com.example.demo.service.SpecialistService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AppointmentService appointmentService;
    private final SpecialistService specialistService;
    private final ServiceCatalogService catalogService;

    public AdminController(AppointmentService appointmentService,
                           SpecialistService specialistService,
                           ServiceCatalogService catalogService) {
        this.appointmentService = appointmentService;
        this.specialistService = specialistService;
        this.catalogService = catalogService;
    }

    // ---------- appointments ----------
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("appointments", appointmentService.findAll());
        return "admin/dashboard";
    }

    @PostMapping("/appointments/{id}/complete")
    public String complete(@PathVariable int id) {
        appointmentService.complete(id);
        return "redirect:/admin";
    }

    @PostMapping("/appointments/{id}/cancel")
    public String cancel(@PathVariable int id) {
        appointmentService.cancel(id);
        return "redirect:/admin";
    }

    @PostMapping("/appointments/{id}/delete")
    public String deleteAppointment(@PathVariable int id) {
        appointmentService.delete(id);
        return "redirect:/admin";
    }

    // ---------- services ----------
    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("services", catalogService.findAll());
        return "admin/services";
    }

    @GetMapping("/services/new")
    public String newService(Model model) {
        model.addAttribute("service", new BeautyService());
        return "admin/service-form";
    }

    @GetMapping("/services/{id}/edit")
    public String editService(@PathVariable int id, Model model) {
        model.addAttribute("service", catalogService.getById(id));
        return "admin/service-form";
    }

    @PostMapping("/services/save")
    public String saveService(@ModelAttribute("service") BeautyService service) {
        if (service.getId() == 0) catalogService.create(service);
        else catalogService.update(service.getId(), service);
        return "redirect:/admin/services";
    }

    @PostMapping("/services/{id}/delete")
    public String deleteService(@PathVariable int id) {
        catalogService.delete(id);
        return "redirect:/admin/services";
    }

    // ---------- specialists ----------
    @GetMapping("/specialists")
    public String specialists(Model model) {
        model.addAttribute("specialists", specialistService.findAll());
        return "admin/specialists";
    }

    @GetMapping("/specialists/new")
    public String newSpecialist(Model model) {
        model.addAttribute("specialist", new Specialist());
        model.addAttribute("allServices", catalogService.findAll());
        return "admin/specialist-form";
    }

    @GetMapping("/specialists/{id}/edit")
    public String editSpecialist(@PathVariable int id, Model model) {
        model.addAttribute("specialist", specialistService.getById(id));
        model.addAttribute("allServices", catalogService.findAll());
        return "admin/specialist-form";
    }

    @PostMapping("/specialists/save")
    public String saveSpecialist(@ModelAttribute("specialist") Specialist specialist,
                                 @RequestParam(required = false) List<Integer> serviceIds) {
        if (specialist.getId() == 0) specialistService.create(specialist, serviceIds);
        else specialistService.update(specialist.getId(), specialist, serviceIds);
        return "redirect:/admin/specialists";
    }

    @PostMapping("/specialists/{id}/delete")
    public String deleteSpecialist(@PathVariable int id) {
        specialistService.delete(id);
        return "redirect:/admin/specialists";
    }
}