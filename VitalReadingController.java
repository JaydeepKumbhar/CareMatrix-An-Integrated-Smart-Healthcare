package com.carematrix.backend.controller;

import com.carematrix.backend.entity.Alert;
import com.carematrix.backend.entity.AlertStatus;
import com.carematrix.backend.entity.Patient;
import com.carematrix.backend.entity.VitalReading;
import com.carematrix.backend.repository.AlertRepository;
import com.carematrix.backend.repository.PatientRepository;
import com.carematrix.backend.repository.VitalReadingRepository;
import com.carematrix.backend.utils.RiskScoreCalculator;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vitals")
public class VitalReadingController {

    private final VitalReadingRepository vitalReadingRepository;
    private final PatientRepository patientRepository;
    private final AlertRepository alertRepository;

    public VitalReadingController(VitalReadingRepository vitalReadingRepository,
                                  PatientRepository patientRepository,
                                  AlertRepository alertRepository) {
        this.vitalReadingRepository = vitalReadingRepository;
        this.patientRepository = patientRepository;
        this.alertRepository = alertRepository;
    }

    // ✅ Add Vital + Auto Alert if CRITICAL
    @PostMapping("/{patientId}")
    public VitalReading addVital(@PathVariable Long patientId,
                                 @RequestBody VitalReading vitalReading) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        vitalReading.setPatient(patient);
        vitalReading.setRecordedAt(LocalDateTime.now());

        VitalReading saved = vitalReadingRepository.save(vitalReading);

        // 🔥 Calculate Risk Score
        int riskScore = RiskScoreCalculator.calculateRiskScore(saved);

        // 🚨 If Critical → Create Alert
        if (riskScore >= 70 &&
                !alertRepository.existsByPatientAndStatus(patient, AlertStatus.ACTIVE)) {

            String message = "🚨 CRITICAL ALERT: Patient "
                    + patient.getName()
                    + " has high risk score: " + riskScore;

            Alert alert = new Alert();
            alert.setMessage(message);
            alert.setPatient(patient);
            alert.setStatus(AlertStatus.ACTIVE);
            alert.setCreatedAt(LocalDateTime.now());

            alertRepository.save(alert);
        }

        return saved;
    }

    // ✅ Get All Vitals
    @GetMapping
    public List<VitalReading> getAllVitals() {
        return vitalReadingRepository.findAll();
    }

    // ✅ Get Critical Count (based on risk calculation)
    @GetMapping("/critical/count")
    public Map<String, Long> getCriticalCount() {

        long count = vitalReadingRepository.findAll()
                .stream()
                .filter(v -> RiskScoreCalculator.calculateRiskScore(v) >= 70)
                .count();

        return Map.of("criticalCount", count);
    }
}
