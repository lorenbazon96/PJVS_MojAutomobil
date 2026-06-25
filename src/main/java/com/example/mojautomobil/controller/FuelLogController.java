package com.example.mojautomobil.controller;

import com.example.mojautomobil.model.FuelLog;
import com.example.mojautomobil.model.Vehicle;
import com.example.mojautomobil.service.FuelLogService;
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
@RequestMapping("/vehicles/{vehicleId}/fuel")
public class FuelLogController {

    private final FuelLogService fuelLogService;
    private final VehicleService vehicleService;

    public FuelLogController(FuelLogService fuelLogService, VehicleService vehicleService) {
        this.fuelLogService = fuelLogService;
        this.vehicleService = vehicleService;
    }

    @GetMapping("/new")
    public String createForm(@PathVariable Long vehicleId, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("fuelLog", new FuelLog());
        return "fuel/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long vehicleId, @PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("fuelLog", fuelLogService.getById(id));
        return "fuel/form";
    }

    @PostMapping("/save")
    public String save(@PathVariable Long vehicleId,
                       @Valid @ModelAttribute("fuelLog") FuelLog fuelLog,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        Vehicle vehicle = vehicleService.getById(vehicleId);
        if (result.hasErrors()) {
            model.addAttribute("vehicle", vehicle);
            return "fuel/form";
        }
        fuelLog.setVehicle(vehicle);
        fuelLogService.save(fuelLog);
        redirectAttributes.addFlashAttribute("message", "Točenje goriva je spremljeno.");
        return "redirect:/vehicles/" + vehicleId;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long vehicleId, @PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        fuelLogService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Točenje goriva je obrisano.");
        return "redirect:/vehicles/" + vehicleId;
    }
}

