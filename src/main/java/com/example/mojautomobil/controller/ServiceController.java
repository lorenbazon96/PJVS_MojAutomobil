package com.example.mojautomobil.controller;

import com.example.mojautomobil.model.ServiceRecord;
import com.example.mojautomobil.model.Vehicle;
import com.example.mojautomobil.service.ServiceRecordService;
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
@RequestMapping("/vehicles/{vehicleId}/services")
public class ServiceController {

    private final ServiceRecordService serviceRecordService;
    private final VehicleService vehicleService;

    public ServiceController(ServiceRecordService serviceRecordService, VehicleService vehicleService) {
        this.serviceRecordService = serviceRecordService;
        this.vehicleService = vehicleService;
    }

    @GetMapping("/new")
    public String createForm(@PathVariable Long vehicleId, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("serviceRecord", new ServiceRecord());
        return "services/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long vehicleId, @PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(vehicleId));
        model.addAttribute("serviceRecord", serviceRecordService.getById(id));
        return "services/form";
    }

    @PostMapping("/save")
    public String save(@PathVariable Long vehicleId,
                       @Valid @ModelAttribute("serviceRecord") ServiceRecord serviceRecord,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        Vehicle vehicle = vehicleService.getById(vehicleId);
        if (result.hasErrors()) {
            model.addAttribute("vehicle", vehicle);
            return "services/form";
        }
        serviceRecord.setVehicle(vehicle);
        serviceRecordService.save(serviceRecord);
        redirectAttributes.addFlashAttribute("message", "Servis je spremljen.");
        return "redirect:/vehicles/" + vehicleId;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long vehicleId, @PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        serviceRecordService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Servis je obrisan.");
        return "redirect:/vehicles/" + vehicleId;
    }
}

