package com.example.demo.repository;

import com.example.demo.model.Client;
import java.util.Optional;

public interface ClientRepository extends BaseRepository<Client> {
    Optional<Client> findByPhone(String phone);
}