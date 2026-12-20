package com.example.demo.repository;

import com.example.demo.model.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends BaseRepository<Appointment> {
    List<Appointment> findBySpecialistAndDate(int specialistId, LocalDate date);
    List<Appointment> findByClientPhone(String phone);
}
