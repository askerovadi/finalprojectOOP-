package com.example.demo.repository;

import com.example.demo.model.BeautyService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class BeautyServiceJdbcRepository implements BeautyServiceRepository {
    private static final RowMapper<BeautyService> MAPPER = (rs, i) -> new BeautyService(
            rs.getInt("id"), rs.getString("name"), rs.getInt("duration_minutes"), rs.getDouble("price"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public BeautyServiceJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc).withTableName("services").usingGeneratedKeyColumns("id");
    }

    @Override
    public List<BeautyService> findAll() {
        return jdbc.query("SELECT * FROM services ORDER BY id", MAPPER);
    }

    @Override
    public Optional<BeautyService> findById(int id) {
        return jdbc.query("SELECT * FROM services WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public List<BeautyService> findBySpecialistId(int specialistId) {
        return jdbc.query("""
                SELECT sv.* FROM services sv
                JOIN specialist_services ss ON ss.service_id = sv.id
                WHERE ss.specialist_id = ? ORDER BY sv.id
                """, MAPPER, specialistId);
    }

    @Override
    public BeautyService save(BeautyService s) {
        if (s.getId() == 0) {
            Number key = insert.executeAndReturnKey(Map.of(
                    "name", s.getName(), "duration_minutes", s.getDurationMinutes(), "price", s.getPrice()));
            s.setId(key.intValue());
        } else {
            jdbc.update("UPDATE services SET name = ?, duration_minutes = ?, price = ? WHERE id = ?",
                    s.getName(), s.getDurationMinutes(), s.getPrice(), s.getId());
        }
        return s;
    }

    @Override
    public void deleteById(int id) {
        jdbc.update("DELETE FROM services WHERE id = ?", id);
    }
}