package com.example.mojautomobil.controller;

import com.example.mojautomobil.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final DashboardService dashboardService;

    public HomeController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("vehicleCount", dashboardService.getVehicleCount());
        model.addAttribute("activeReminderCount", dashboardService.getActiveReminderCount());
        model.addAttribute("totalCost", dashboardService.getTotalCost());
        model.addAttribute("upcomingReminders", dashboardService.getUpcomingReminders());
        model.addAttribute("vehicles", dashboardService.getRecentVehicles());
        return "dashboard";
    }
}

