package com.carematrix.backend.controller;

import com.carematrix.backend.dto.DashboardResponse;
import com.carematrix.backend.entity.VitalReading;
import com.carematrix.backend.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final DashboardService dashboardService;

    public PatientController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // Full dashboard (all patients)
    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {
        return dashboardService.getDashboardData();
    }

    // Trends for specific patient
    @GetMapping("/{id}/trends")
    public List<VitalReading> getPatientTrends(@PathVariable Long id) {
        return dashboardService.getPatientTrends(id);
    }
}
