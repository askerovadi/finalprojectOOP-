package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.BeautyService;
import com.example.demo.repository.BeautyServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCatalogService {
    private final BeautyServiceRepository repository;

    public ServiceCatalogService(BeautyServiceRepository repository) {
        this.repository = repository;
    }

    public List<BeautyService> findAll() { return repository.findAll(); }

    public BeautyService getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + id));
    }

    public BeautyService create(BeautyService s) {
        validate(s);
        return repository.save(s);
    }

    public BeautyService update(int id, BeautyService s) {
        getById(id);
        validate(s);
        s.setId(id);
        return repository.save(s);
    }

    public void delete(int id) {
        getById(id);
        repository.deleteById(id);
    }

    private void validate(BeautyService s) {
        if (s.getName() == null || s.getName().isBlank())
            throw new InvalidDataException("Service name must not be empty");
        if (s.getDurationMinutes() <= 0)
            throw new InvalidDataException("Duration must be positive");
        if (s.getPrice() < 0)
            throw new InvalidDataException("Price must not be negative");
    }
}