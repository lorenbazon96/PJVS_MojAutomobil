package com.example.mojautomobil.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Marka je obavezna.")
    @Column(nullable = false)
    private String brand;

    @NotBlank(message = "Model je obavezan.")
    @Column(nullable = false)
    private String model;

    @NotNull(message = "Godina proizvodnje je obavezna.")
    @Min(value = 1900, message = "Godina mora biti veća od 1900.")
    @Max(value = 2100, message = "Godina ne može biti veća od 2100.")
    @Column(name = "production_year", nullable = false)
    private Integer year;

    @NotBlank(message = "Registracijska oznaka je obavezna.")
    @Column(nullable = false)
    private String registration;

    @NotNull(message = "Kilometraža je obavezna.")
    @PositiveOrZero(message = "Kilometraža ne može biti negativna.")
    @Column(nullable = false)
    private Integer mileage;

    @NotNull(message = "Datum isteka registracije je obavezan.")
    @Column(name = "registration_expiry", nullable = false)
    private LocalDate registrationExpiry;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("date DESC")
    private List<ServiceRecord> services = new ArrayList<>();

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("date DESC")
    private List<FuelLog> fuelLogs = new ArrayList<>();

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dueDate ASC")
    private List<Reminder> reminders = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public LocalDate getRegistrationExpiry() {
        return registrationExpiry;
    }

    public void setRegistrationExpiry(LocalDate registrationExpiry) {
        this.registrationExpiry = registrationExpiry;
    }

    public List<ServiceRecord> getServices() {
        return services;
    }

    public void setServices(List<ServiceRecord> services) {
        this.services = services;
    }

    public List<FuelLog> getFuelLogs() {
        return fuelLogs;
    }

    public void setFuelLogs(List<FuelLog> fuelLogs) {
        this.fuelLogs = fuelLogs;
    }

    public List<Reminder> getReminders() {
        return reminders;
    }

    public void setReminders(List<Reminder> reminders) {
        this.reminders = reminders;
    }
}

