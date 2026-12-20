package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

public interface BaseRepository<T> {
    List<T> findAll();
    Optional<T> findById(int id);
    T save(T entity);          // id == 0 -> INSERT, иначе UPDATE
    void deleteById(int id);
}