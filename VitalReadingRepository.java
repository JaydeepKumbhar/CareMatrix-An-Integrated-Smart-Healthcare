package com.carematrix.backend.repository;

import com.carematrix.backend.entity.Patient;
import com.carematrix.backend.entity.VitalReading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VitalReadingRepository
        extends JpaRepository<VitalReading, Long> {

    VitalReading findTopByPatientOrderByRecordedAtDesc(Patient patient);

    List<VitalReading> findTop10ByPatientOrderByRecordedAtDesc(Patient patient);

    List<VitalReading> findByPatientId(Long id);
}