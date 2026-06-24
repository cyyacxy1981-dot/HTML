package com.example.demo.service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public abstract class BaseService<T, ID> {

    protected final JpaRepository<T, ID> repository;

    public BaseService(JpaRepository<T, ID> repository) {
        this.repository = repository;
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public Optional<T> findById(ID id) {
        return repository.findById(id);
    }

    public T save(T entity) {
        return repository.save(entity);
    }

    public T update(ID id, T entity) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("记录不存在，ID: " + id);
        }
        return repository.save(entity);
    }

    public void deleteById(ID id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("记录不存在，ID: " + id);
        }
        repository.deleteById(id);
    }
}
