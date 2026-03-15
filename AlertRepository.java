package com.carematrix.backend.repository;

import com.carematrix.backend.entity.Alert;
import com.carematrix.backend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.carematrix.backend.entity.AlertStatus;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByPatient(Patient patient);
    boolean existsByPatientAndStatus(Patient patient, AlertStatus status);
    long countByStatus(AlertStatus status);

    List<Alert> findByStatus(AlertStatus alertStatus);
}

