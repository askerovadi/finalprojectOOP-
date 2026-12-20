package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.SlotAlreadyBookedException;
import com.example.demo.model.*;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {
    private static final LocalTime OPEN = LocalTime.of(9, 0);
    private static final LocalTime CLOSE = LocalTime.of(18, 0);

    private final AppointmentRepository appointmentRepository;
    private final ClientRepository clientRepository;
    private final SpecialistService specialistService;
    private final ServiceCatalogService catalogService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              ClientRepository clientRepository,
                              SpecialistService specialistService,
                              ServiceCatalogService catalogService) {
        this.appointmentRepository = appointmentRepository;
        this.clientRepository = clientRepository;
        this.specialistService = specialistService;
        this.catalogService = catalogService;
    }

    public List<Appointment> findAll() { return appointmentRepository.findAll(); }

    public List<Appointment> findByClientPhone(String phone) {
        return appointmentRepository.findByClientPhone(phone);
    }

    public Appointment getById(int id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + id));
    }

    public Appointment book(String clientName, String phone, int specialistId, int serviceId,
                            LocalDate date, LocalTime time) {
        if (clientName == null || clientName.isBlank() || phone == null || phone.isBlank())
            throw new InvalidDataException("Client name and phone are required");
        if (date == null || time == null)
            throw new InvalidDataException("Date and time are required");
        if (LocalDateTime.of(date, time).isBefore(LocalDateTime.now()))
            throw new InvalidDataException("Cannot book an appointment in the past");

        Specialist specialist = specialistService.getById(specialistId);
        BeautyService service = catalogService.getById(serviceId);

        if (!specialist.getServices().contains(service))
            throw new InvalidDataException(specialist.getFullName() + " does not provide this service");

        LocalTime end = time.plusMinutes(service.getDurationMinutes());
        if (time.isBefore(OPEN) || end.isAfter(CLOSE))
            throw new InvalidDataException("Working hours are 09:00 - 18:00");

        for (Appointment existing : appointmentRepository.findBySpecialistAndDate(specialistId, date)) {
            if (existing.getStatus() != AppointmentStatus.BOOKED) continue;
            if (time.isBefore(existing.getEndTime()) && existing.getStartTime().isBefore(end))
                throw new SlotAlreadyBookedException("This time is already booked for " + specialist.getFullName());
        }

        Client client = clientRepository.findByPhone(phone)
                .orElseGet(() -> clientRepository.save(new Client(0, clientName, phone)));

        return appointmentRepository.save(
                new Appointment(0, client, specialist, service, date, time, AppointmentStatus.BOOKED));
    }

    public void cancel(int id) {
        Appointment a = getById(id);
        if (a.getStatus() == AppointmentStatus.COMPLETED)
            throw new InvalidDataException("Completed appointment cannot be cancelled");
        a.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(a);
    }

    public void complete(int id) {
        Appointment a = getById(id);
        if (a.getStatus() != AppointmentStatus.BOOKED)
            throw new InvalidDataException("Only booked appointments can be completed");
        a.setStatus(AppointmentStatus.COMPLETED);
        appointmentRepository.save(a);
    }
    public void cancelByClient(int id, String phone) {
        Appointment a = getById(id);
        if (!a.getClient().getPhone().equals(phone))
            throw new InvalidDataException("Phone does not match this appointment");
        cancel(id);
    }

    public void delete(int id) {
        getById(id);
        appointmentRepository.deleteById(id);
    }
}