package com.example.mojautomobil.service;

import com.example.mojautomobil.model.Reminder;
import com.example.mojautomobil.model.ReminderStatus;
import com.example.mojautomobil.repository.ReminderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReminderService {

    private final ReminderRepository repository;

    public ReminderService(ReminderRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Reminder getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Podsjetnik s ID-em " + id + " ne postoji."));
    }

    public Reminder save(Reminder reminder) {
        return repository.save(reminder);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public void markDone(Long id) {
        Reminder reminder = getById(id);
        reminder.setStatus(ReminderStatus.DONE);
        repository.save(reminder);
    }
}

