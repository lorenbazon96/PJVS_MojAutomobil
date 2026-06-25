package com.example.mojautomobil.service;

import com.example.mojautomobil.model.Reminder;
import com.example.mojautomobil.model.ReminderStatus;
import com.example.mojautomobil.model.Vehicle;
import com.example.mojautomobil.repository.ReminderRepository;
import com.example.mojautomobil.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final VehicleRepository vehicleRepository;
    private final ReminderRepository reminderRepository;
    private final VehicleService vehicleService;

    public DashboardService(VehicleRepository vehicleRepository,
                            ReminderRepository reminderRepository,
                            VehicleService vehicleService) {
        this.vehicleRepository = vehicleRepository;
        this.reminderRepository = reminderRepository;
        this.vehicleService = vehicleService;
    }

    public long getVehicleCount() {
        return vehicleRepository.count();
    }

    public long getActiveReminderCount() {
        return reminderRepository.countByStatus(ReminderStatus.ACTIVE);
    }

    public BigDecimal getTotalCost() {
        BigDecimal total = BigDecimal.ZERO;
        for (Vehicle vehicle : vehicleRepository.findAll()) {
            total = total.add(vehicleService.totalCost(vehicle));
        }
        return total;
    }

    public List<Reminder> getUpcomingReminders() {
        return reminderRepository.findByStatusAndDueDateLessThanEqualOrderByDueDateAsc(
                ReminderStatus.ACTIVE, LocalDate.now().plusDays(30));
    }

    public List<Vehicle> getRecentVehicles() {
        return vehicleService.findAllSimple();
    }
}
