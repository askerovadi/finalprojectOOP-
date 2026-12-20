package com.example.demo.repository;

import com.example.demo.model.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AppointmentJdbcRepository implements AppointmentRepository {
    private static final String SELECT = """
            SELECT a.id, a.appointment_date, a.start_time, a.status,
                   c.id AS c_id, c.full_name AS c_name, c.phone AS c_phone,
                   sp.id AS sp_id, sp.full_name AS sp_name, sp.specialization AS sp_spec,
                   sv.id AS sv_id, sv.name AS sv_name, sv.duration_minutes AS sv_dur, sv.price AS sv_price
            FROM appointments a
            JOIN clients c ON a.client_id = c.id
            JOIN specialists sp ON a.specialist_id = sp.id
            JOIN services sv ON a.service_id = sv.id
            """;

    private static final RowMapper<Appointment> MAPPER = (rs, i) -> {
        Client c = new Client(rs.getInt("c_id"), rs.getString("c_name"), rs.getString("c_phone"));
        Specialist sp = new Specialist(rs.getInt("sp_id"), rs.getString("sp_name"), rs.getString("sp_spec"));
        BeautyService sv = new BeautyService(rs.getInt("sv_id"), rs.getString("sv_name"),
                rs.getInt("sv_dur"), rs.getDouble("sv_price"));
        return new Appointment(rs.getInt("id"), c, sp, sv,
                rs.getObject("appointment_date", LocalDate.class),
                rs.getObject("start_time", LocalTime.class),
                AppointmentStatus.valueOf(rs.getString("status")));
    };

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public AppointmentJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc).withTableName("appointments").usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Appointment> findAll() {
        return jdbc.query(SELECT + " ORDER BY a.appointment_date, a.start_time", MAPPER);
    }

    @Override
    public Optional<Appointment> findById(int id) {
        return jdbc.query(SELECT + " WHERE a.id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public List<Appointment> findBySpecialistAndDate(int specialistId, LocalDate date) {
        return jdbc.query(SELECT + " WHERE a.specialist_id = ? AND a.appointment_date = ?",
                MAPPER, specialistId, Date.valueOf(date));
    }

    @Override
    public List<Appointment> findByClientPhone(String phone) {
        return jdbc.query(SELECT + " WHERE c.phone = ? ORDER BY a.appointment_date, a.start_time",
                MAPPER, phone);
    }

    @Override
    public Appointment save(Appointment a) {
        if (a.getId() == 0) {
            Map<String, Object> params = new HashMap<>();
            params.put("client_id", a.getClient().getId());
            params.put("specialist_id", a.getSpecialist().getId());
            params.put("service_id", a.getService().getId());
            params.put("appointment_date", Date.valueOf(a.getDate()));
            params.put("start_time", Time.valueOf(a.getStartTime()));
            params.put("status", a.getStatus().name());
            a.setId(insert.executeAndReturnKey(params).intValue());
        } else {
            jdbc.update("""
                    UPDATE appointments SET client_id = ?, specialist_id = ?, service_id = ?,
                    appointment_date = ?, start_time = ?, status = ? WHERE id = ?
                    """,
                    a.getClient().getId(), a.getSpecialist().getId(), a.getService().getId(),
                    Date.valueOf(a.getDate()), Time.valueOf(a.getStartTime()), a.getStatus().name(), a.getId());
        }
        return a;
    }

    @Override
    public void deleteById(int id) {
        jdbc.update("DELETE FROM appointments WHERE id = ?", id);
    }
}