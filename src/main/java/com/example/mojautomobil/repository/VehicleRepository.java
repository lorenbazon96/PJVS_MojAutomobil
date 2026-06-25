package com.example.mojautomobil.repository;

import com.example.mojautomobil.model.Vehicle;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByBrandContainingIgnoreCaseOrModelContainingIgnoreCaseOrRegistrationContainingIgnoreCase(
            String brand, String model, String registration, Sort sort);
}

