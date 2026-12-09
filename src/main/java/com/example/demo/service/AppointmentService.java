package com.example.demo.service;
import com.example.demo.model.Appointment;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@Service
public class AppointmentService {
    private final JdbcTemplate jdbcTemplate;
    public AppointmentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    // GET all appointments
    public List<Appointment> getAllAppointments() {
        String sql = "SELECT * FROM appointments ORDER BY id";
        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Appointment.class)
        );
    }
    // GET appointment by ID
    public Appointment getAppointmentById(int id) {
        String sql = "SELECT * FROM appointments WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    new BeanPropertyRowMapper<>(Appointment.class),
                    id
            );
        } catch (EmptyResultDataAccessException e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Appointment not found");
        }
    }
    // POST: create appointment
    public void addAppointment(Appointment appointment) {
        validateAppointment(appointment);
        String sql = """
                INSERT INTO appointments
                (client_name, service_type, appointment_date, price, status)
                VALUES (?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(
                sql,
                appointment.getClientName(),
                appointment.getServiceType(),
                appointment.getAppointmentDate(),
                appointment.getPrice(),
                appointment.getStatus()
        );
    }
    // PUT: update appointment
    public void updateAppointment(int id, Appointment appointment) {
        validateAppointment(appointment);
        String sql = """
                UPDATE appointments
                SET client_name = ?,
                    service_type = ?,
                    appointment_date = ?,
                    price = ?,
                    status = ?
                WHERE id = ?
                """;
        int rows = jdbcTemplate.update(
                sql,
                appointment.getClientName(),
                appointment.getServiceType(),
                appointment.getAppointmentDate(),
                appointment.getPrice(),
                appointment.getStatus(),
                id
        );
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Appointment not found");
        }
    }
    // DELETE appointment
    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id = ?";
        int rows = jdbcTemplate.update(sql, id);
        if (rows == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Appointment not found");
        }
    }
    // Validate input data
    private void validateAppointment(Appointment appointment) {
        if (appointment.getClientName() == null
                || appointment.getClientName().isBlank()
                || appointment.getServiceType() == null
                || appointment.getServiceType().isBlank()
                || appointment.getAppointmentDate() == null
                || appointment.getAppointmentDate().isBlank()
                || appointment.getStatus() == null
                || appointment.getStatus().isBlank()
                || !Double.isFinite(appointment.getPrice())
                || appointment.getPrice() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid appointment data");
        }
    }
}

