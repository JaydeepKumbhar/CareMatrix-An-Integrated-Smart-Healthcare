//package com.carematrix.backend.controller;
//
//import com.carematrix.backend.dto.DashboardResponse;
//import com.carematrix.backend.dto.DashboardResponse.PatientSummary;
//import com.carematrix.backend.entity.AlertStatus;
//import com.carematrix.backend.entity.Patient;
//import com.carematrix.backend.entity.VitalReading;
//import com.carematrix.backend.repository.AlertRepository;
//import com.carematrix.backend.repository.PatientRepository;
//import com.carematrix.backend.repository.VitalReadingRepository;
//import com.carematrix.backend.utils.StatusMapper;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//public class DashboardController {
//
//    private final PatientRepository patientRepository;
//    private final VitalReadingRepository vitalReadingRepository;
//    private final AlertRepository alertRepository;
//
//    public DashboardController(PatientRepository patientRepository,
//                               VitalReadingRepository vitalReadingRepository,
//                               AlertRepository alertRepository) {
//        this.patientRepository = patientRepository;
//        this.vitalReadingRepository = vitalReadingRepository;
//        this.alertRepository = alertRepository;
//    }
//
//    @GetMapping("/dashboard")
//    public DashboardResponse getDashboard() {
//
//        long activeAlerts = alertRepository.countByStatus(AlertStatus.ACTIVE);
//
//        List<Patient> patients = patientRepository.findAll();
//        long totalPatients = patients.size();
//
//        long totalCritical = vitalReadingRepository.findAll().stream()
//                .filter(v -> v.getStatus() != null &&
//                        v.getStatus().name().equalsIgnoreCase("CRITICAL"))
//                .count();
//
//        List<PatientSummary> patientSummaries = patients.stream().map(patient -> {
//
//            VitalReading latest =
//                    vitalReadingRepository.findTopByPatientOrderByRecordedAtDesc(patient);
//
//            String status = latest != null
//                    ? StatusMapper.getStatusEmoji(latest.getStatus())
//                    : "N/A";
//
//            return new PatientSummary(
//                    patient.getId(),
//                    patient.getName(),
//                    status,
//                    latest != null ? latest.getRecordedAt() : null
//            );
//
//        }).collect(Collectors.toList());
//
//        return new DashboardResponse(
//                totalPatients,
//                totalCritical,
//                activeAlerts,
//                patientSummaries
//        );
//    }
//}
package com.carematrix.backend.controller;

import com.carematrix.backend.dto.DashboardResponse;
import com.carematrix.backend.entity.VitalReading;
import com.carematrix.backend.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DashboardController {

    private final DashboardService dashboardService;
    @GetMapping("/dashboard/patients/{id}/trends")
    public List<VitalReading> getTrends(@PathVariable Long id) {
        return dashboardService.getPatientTrends(id);
    }
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {
        return dashboardService.getDashboardData();
    }
}