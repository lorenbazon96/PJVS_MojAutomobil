package com.example.mojautomobil.model;

public enum ReminderStatus {
    ACTIVE("Aktivan"),
    DONE("Izvršen");

    private final String label;

    ReminderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

