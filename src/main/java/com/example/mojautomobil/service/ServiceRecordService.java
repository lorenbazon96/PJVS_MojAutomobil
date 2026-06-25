package com.example.mojautomobil.service;

import com.example.mojautomobil.model.ServiceRecord;
import com.example.mojautomobil.repository.ServiceRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceRecordService {

    private final ServiceRecordRepository repository;

    public ServiceRecordService(ServiceRecordRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public ServiceRecord getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Servis s ID-em " + id + " ne postoji."));
    }

    public ServiceRecord save(ServiceRecord serviceRecord) {
        return repository.save(serviceRecord);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

