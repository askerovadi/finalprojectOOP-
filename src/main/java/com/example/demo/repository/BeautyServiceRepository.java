package com.example.demo.repository;

import com.example.demo.model.BeautyService;
import java.util.List;

public interface BeautyServiceRepository extends BaseRepository<BeautyService> {
    List<BeautyService> findBySpecialistId(int specialistId);
}