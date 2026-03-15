package com.carematrix.backend.service;

import com.carematrix.backend.dto.AlertSummary;
import com.carematrix.backend.dto.DashboardResponse;
import com.carematrix.backend.dto.PatientSummary;
import com.carematrix.backend.entity.Alert;
import com.carematrix.backend.entity.AlertStatus;
import com.carematrix.backend.entity.Patient;
import com.carematrix.backend.entity.VitalReading;
import com.carematrix.backend.repository.AlertRepository;
import com.carematrix.backend.repository.PatientRepository;
import com.carematrix.backend.repository.VitalReadingRepository;
import com.carematrix.backend.utils.RiskScoreCalculator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final PatientRepository patientRepository;
    private final VitalReadingRepository vitalReadingRepository;
    private final AlertRepository alertRepository;

    public DashboardService(PatientRepository patientRepository,
                            VitalReadingRepository vitalReadingRepository,
                            AlertRepository alertRepository) {
        this.patientRepository = patientRepository;
        this.vitalReadingRepository = vitalReadingRepository;
        this.alertRepository = alertRepository;
    }

    public DashboardResponse getDashboardData() {

        // 1️⃣ Get all patients
        List<Patient> patients = patientRepository.findAll();
        long totalPatients = patients.size();

        // 2️⃣ Create patient summaries
        List<PatientSummary> patientSummaries =
                patients.stream()
                        .map(this::mapToSummary)
                        .collect(Collectors.toList());

        // 3️⃣ Count critical patients
        long totalCritical =
                patientSummaries.stream()
                        .filter(p -> p.getStatus().contains("CRITICAL"))
                        .count();

        // 4️⃣ Active alert count
        long activeAlerts = alertRepository.countByStatus(AlertStatus.ACTIVE);

        // 5️⃣ Convert Alerts → AlertSummary DTO safely
        List<AlertSummary> alertSummaries =
                alertRepository.findByStatus(AlertStatus.ACTIVE)
                        .stream()
                        .map(this::mapToAlertSummary)
                        .collect(Collectors.toList());

        return new DashboardResponse(
                totalPatients,
                totalCritical,
                activeAlerts,
                patientSummaries,
                alertSummaries
        );
    }

    private PatientSummary mapToSummary(Patient patient) {

        VitalReading latest =
                vitalReadingRepository
                        .findTopByPatientOrderByRecordedAtDesc(patient);

        Integer riskScore = null;
        String status;

        if (latest != null) {
            riskScore = RiskScoreCalculator.calculateRiskScore(latest);
            status = RiskScoreCalculator.getRiskLevel(riskScore);
        } else {
            status = "N/A";
        }

        return new PatientSummary(
                patient.getId(),
                patient.getName(),
                status,
                latest != null ? latest.getRecordedAt() : null,
                riskScore
        );
    }

    private AlertSummary mapToAlertSummary(Alert alert) {

        String patientName =
                alert.getPatient() != null
                        ? alert.getPatient().getName()
                        : "Unknown";

        return new AlertSummary(
                patientName,
                alert.getMessage(),
                alert.getCreatedAt()
        );
    }

    public List<VitalReading> getPatientTrends(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return vitalReadingRepository
                .findTop10ByPatientOrderByRecordedAtDesc(patient);
    }
}