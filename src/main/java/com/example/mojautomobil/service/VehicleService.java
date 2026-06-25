package com.example.mojautomobil.service;

import com.example.mojautomobil.model.FuelLog;
import com.example.mojautomobil.model.ServiceRecord;
import com.example.mojautomobil.model.Vehicle;
import com.example.mojautomobil.repository.VehicleRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional(readOnly = true)
    public List<Vehicle> findAll(String search, String sortField, String sortDir) {
        Sort sort = buildSort(sortField, sortDir);
        if (search != null && !search.isBlank()) {
            String term = search.trim();
            return vehicleRepository
                    .findByBrandContainingIgnoreCaseOrModelContainingIgnoreCaseOrRegistrationContainingIgnoreCase(
                            term, term, term, sort);
        }
        return vehicleRepository.findAll(sort);
    }

    private Sort buildSort(String sortField, String sortDir) {
        String field = "brand";
        if ("model".equals(sortField) || "year".equals(sortField)
                || "registrationExpiry".equals(sortField) || "mileage".equals(sortField)) {
            field = sortField;
        }
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        return Sort.by(direction, field);
    }

    @Transactional(readOnly = true)
    public Vehicle getById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vozilo s ID-em " + id + " ne postoji."));
    }

    public Vehicle save(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Vehicle> findAllSimple() {
        return vehicleRepository.findAll(Sort.by("brand", "model"));
    }

    public BigDecimal totalServiceCost(Vehicle vehicle) {
        BigDecimal total = BigDecimal.ZERO;
        for (ServiceRecord service : vehicle.getServices()) {
            if (service.getPrice() != null) {
                total = total.add(service.getPrice());
            }
        }
        return total;
    }

    public BigDecimal totalFuelCost(Vehicle vehicle) {
        BigDecimal total = BigDecimal.ZERO;
        for (FuelLog fuelLog : vehicle.getFuelLogs()) {
            if (fuelLog.getPrice() != null) {
                total = total.add(fuelLog.getPrice());
            }
        }
        return total;
    }

    public BigDecimal totalCost(Vehicle vehicle) {
        return totalServiceCost(vehicle).add(totalFuelCost(vehicle));
    }
}
