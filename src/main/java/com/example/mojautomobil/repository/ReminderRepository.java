package com.example.mojautomobil.repository;

import com.example.mojautomobil.model.Reminder;
import com.example.mojautomobil.model.ReminderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    long countByStatus(ReminderStatus status);

    List<Reminder> findByStatusAndDueDateLessThanEqualOrderByDueDateAsc(ReminderStatus status, LocalDate dueDate);
}
