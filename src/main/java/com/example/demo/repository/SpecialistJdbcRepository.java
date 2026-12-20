package com.example.demo.repository;

import com.example.demo.model.BeautyService;
import com.example.demo.model.Specialist;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class SpecialistJdbcRepository implements SpecialistRepository {
    private static final RowMapper<Specialist> MAPPER = (rs, i) ->
            new Specialist(rs.getInt("id"), rs.getString("full_name"), rs.getString("specialization"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;
    private final BeautyServiceRepository serviceRepository;

    public SpecialistJdbcRepository(JdbcTemplate jdbc, BeautyServiceRepository serviceRepository) {
        this.jdbc = jdbc;
        this.serviceRepository = serviceRepository;
        this.insert = new SimpleJdbcInsert(jdbc).withTableName("specialists").usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Specialist> findAll() {
        List<Specialist> list = jdbc.query("SELECT * FROM specialists ORDER BY id", MAPPER);
        list.forEach(this::loadServices);
        return list;
    }

    @Override
    public Optional<Specialist> findById(int id) {
        Optional<Specialist> result = jdbc.query("SELECT * FROM specialists WHERE id = ?", MAPPER, id)
                .stream().findFirst();
        result.ifPresent(this::loadServices);
        return result;
    }

    private void loadServices(Specialist s) {
        s.setServices(serviceRepository.findBySpecialistId(s.getId()));
    }

    @Override
    public Specialist save(Specialist s) {
        if (s.getId() == 0) {
            Number key = insert.executeAndReturnKey(
                    Map.of("full_name", s.getFullName(), "specialization", s.getSpecialization()));
            s.setId(key.intValue());
        } else {
            jdbc.update("UPDATE specialists SET full_name = ?, specialization = ? WHERE id = ?",
                    s.getFullName(), s.getSpecialization(), s.getId());
        }
        // обновляем связь N:M
        jdbc.update("DELETE FROM specialist_services WHERE specialist_id = ?", s.getId());
        for (BeautyService sv : s.getServices()) {
            jdbc.update("INSERT INTO specialist_services (specialist_id, service_id) VALUES (?, ?)",
                    s.getId(), sv.getId());
        }
        return s;
    }

    @Override
    public void deleteById(int id) {
        jdbc.update("DELETE FROM specialists WHERE id = ?", id);
    }
}