package com.example.demo.repository;

import com.example.demo.model.Client;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class ClientJdbcRepository implements ClientRepository {
    private static final RowMapper<Client> MAPPER = (rs, i) ->
            new Client(rs.getInt("id"), rs.getString("full_name"), rs.getString("phone"));

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public ClientJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insert = new SimpleJdbcInsert(jdbc).withTableName("clients").usingGeneratedKeyColumns("id");
    }

    @Override
    public List<Client> findAll() {
        return jdbc.query("SELECT * FROM clients ORDER BY id", MAPPER);
    }

    @Override
    public Optional<Client> findById(int id) {
        return jdbc.query("SELECT * FROM clients WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    @Override
    public Optional<Client> findByPhone(String phone) {
        return jdbc.query("SELECT * FROM clients WHERE phone = ?", MAPPER, phone).stream().findFirst();
    }

    @Override
    public Client save(Client c) {
        if (c.getId() == 0) {
            Number key = insert.executeAndReturnKey(Map.of("full_name", c.getFullName(), "phone", c.getPhone()));
            c.setId(key.intValue());
        } else {
            jdbc.update("UPDATE clients SET full_name = ?, phone = ? WHERE id = ?",
                    c.getFullName(), c.getPhone(), c.getId());
        }
        return c;
    }

    @Override
    public void deleteById(int id) {
        jdbc.update("DELETE FROM clients WHERE id = ?", id);
    }
}