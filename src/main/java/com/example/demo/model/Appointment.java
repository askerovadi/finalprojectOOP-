package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Appointment {
    private int id;
    private Client client;           // N:1
    private Specialist specialist;   // N:1
    private BeautyService service;   // N:1
    private LocalDate date;
    private LocalTime startTime;
    private AppointmentStatus status;

    public Appointment() {}
    public Appointment(int id, Client client, Specialist specialist, BeautyService service,
                       LocalDate date, LocalTime startTime, AppointmentStatus status) {
        this.id = id; this.client = client; this.specialist = specialist; this.service = service;
        this.date = date; this.startTime = startTime; this.status = status;
    }

    public LocalTime getEndTime() { return startTime.plusMinutes(service.getDurationMinutes()); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Specialist getSpecialist() { return specialist; }
    public void setSpecialist(Specialist specialist) { this.specialist = specialist; }
    public BeautyService getService() { return service; }
    public void setService(BeautyService service) { this.service = service; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((Appointment) o).id;
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
    @Override
    public String toString() {
        return "Appointment{id=" + id + ", date=" + date + ", startTime=" + startTime + ", status=" + status + "}";
    }
}