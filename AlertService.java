package com.carematrix.backend.service;
import com.carematrix.backend.entity.AlertStatus;
import com.carematrix.backend.entity.Alert;
import com.carematrix.backend.entity.Patient;
import com.carematrix.backend.repository.AlertRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public void createAlert(Patient patient, String vitalType, double value, AlertStatus status) {

        Alert alert = new Alert();
        alert.setPatient(patient);
        alert.setVitalType(vitalType);
        alert.setValue(value);
        alert.setStatus(status);
        alert.setTimestamp(LocalDateTime.now());

        alertRepository.save(alert);
    }
}
