package com.example.mojautomobil.service;

import com.example.mojautomobil.model.FuelLog;
import com.example.mojautomobil.repository.FuelLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FuelLogService {

    private final FuelLogRepository repository;

    public FuelLogService(FuelLogRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public FuelLog getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Točenje goriva s ID-em " + id + " ne postoji."));
    }

    public FuelLog save(FuelLog fuelLog) {
        return repository.save(fuelLog);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

