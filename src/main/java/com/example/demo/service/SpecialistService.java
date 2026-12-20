package com.example.demo.service;

import com.example.demo.exception.InvalidDataException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.BeautyService;
import com.example.demo.model.Specialist;
import com.example.demo.repository.SpecialistRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SpecialistService {
    private final SpecialistRepository repository;
    private final ServiceCatalogService catalogService;

    public SpecialistService(SpecialistRepository repository, ServiceCatalogService catalogService) {
        this.repository = repository;
        this.catalogService = catalogService;
    }

    public List<Specialist> findAll() { return repository.findAll(); }

    public Specialist getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specialist not found: " + id));
    }

    public Specialist create(Specialist s, List<Integer> serviceIds) {
        validate(s);
        s.setServices(resolveServices(serviceIds));
        return repository.save(s);
    }

    public Specialist update(int id, Specialist s, List<Integer> serviceIds) {
        getById(id);
        validate(s);
        s.setId(id);
        s.setServices(resolveServices(serviceIds));
        return repository.save(s);
    }

    public void delete(int id) {
        getById(id);
        repository.deleteById(id);
    }

    private List<BeautyService> resolveServices(List<Integer> serviceIds) {
        List<BeautyService> result = new ArrayList<>();
        if (serviceIds != null) {
            for (Integer sid : serviceIds) result.add(catalogService.getById(sid));
        }
        return result;
    }

    private void validate(Specialist s) {
        if (s.getFullName() == null || s.getFullName().isBlank()
                || s.getSpecialization() == null || s.getSpecialization().isBlank())
            throw new InvalidDataException("Name and specialization must not be empty");
    }
}