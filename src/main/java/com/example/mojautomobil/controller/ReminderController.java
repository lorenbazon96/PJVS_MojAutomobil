package com.example.mojautomobil.controller;

import com.example.mojautomobil.model.Reminder;
import com.example.mojautomobil.model.ReminderStatus;
import com.example.mojautomobil.model.Vehicle;
import com.example.mojautomobil.service.ReminderService;
import com.example.mojautomobil.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/vehicles/{vehicleId}/reminders")
public class ReminderController {

    private final ReminderService reminderService;
    private final VehicleService vehicleService;

    public ReminderController(ReminderService reminderService, VehicleService vehicleService) {
        this.reminderService = reminderService;
        this.vehicleService = vehicleService;
    }

    @ModelAttribute("statuses")
    public ReminderStatus[] statuses() {
        return ReminderStatus.values();
    }

    @GetMapping("/new")
    public String createForm(@PathVariable Long vehicleId, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("reminder", new Reminder());
        return "reminders/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long vehicleId, @PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("reminder", reminderService.getById(id));
        return "reminders/form";
    }

    @PostMapping("/save")
    public String save(@PathVariable Long vehicleId,
                       @Valid @ModelAttribute("reminder") Reminder reminder,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        Vehicle vehicle = vehicleService.getById(vehicleId);
        if (result.hasErrors()) {
            model.addAttribute("vehicle", vehicle);
            return "reminders/form";
        }
        reminder.setVehicle(vehicle);
        reminderService.save(reminder);
        redirectAttributes.addFlashAttribute("message", "Podsjetnik je spremljen.");
        return "redirect:/vehicles/" + vehicleId;
    }

    @PostMapping("/{id}/done")
    public String markDone(@PathVariable Long vehicleId, @PathVariable Long id,
                           RedirectAttributes redirectAttributes) {
        reminderService.markDone(id);
        redirectAttributes.addFlashAttribute("message", "Podsjetnik je označen kao izvršen.");
        return "redirect:/vehicles/" + vehicleId;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long vehicleId, @PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        reminderService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Podsjetnik je obrisan.");
        return "redirect:/vehicles/" + vehicleId;
    }
}

