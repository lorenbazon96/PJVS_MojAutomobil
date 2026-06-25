package com.example.mojautomobil.controller;

import com.example.mojautomobil.model.Vehicle;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String search,
                       @RequestParam(defaultValue = "brand") String sortField,
                       @RequestParam(defaultValue = "asc") String sortDir,
                       Model model) {
        model.addAttribute("vehicles", vehicleService.findAll(search, sortField, sortDir));
        model.addAttribute("search", search);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseDir", "asc".equalsIgnoreCase(sortDir) ? "desc" : "asc");
        return "vehicles/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Vehicle vehicle = vehicleService.getById(id);
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("totalServiceCost", vehicleService.totalServiceCost(vehicle));
        model.addAttribute("totalCost", vehicleService.totalCost(vehicle));
        return "vehicles/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        return "vehicles/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(id));
        return "vehicles/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("vehicle") Vehicle vehicle,
                       BindingResult result,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "vehicles/form";
        }
        boolean isNew = vehicle.getId() == null;
        Vehicle saved = vehicleService.save(vehicle);
        redirectAttributes.addFlashAttribute("message",
                isNew ? "Vozilo je uspješno dodano." : "Vozilo je uspješno ažurirano.");
        return "redirect:/vehicles/" + saved.getId();
    }

    @GetMapping("/{id}/delete")
    public String confirmDelete(@PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.getById(id));
        return "vehicles/delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        vehicleService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Vozilo je obrisano.");
        return "redirect:/vehicles";
    }
}
