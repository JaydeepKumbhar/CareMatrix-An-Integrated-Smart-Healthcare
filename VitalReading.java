package com.carematrix.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class VitalReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer heartRate;
    private Integer spo2;
    private Integer steps;

    private LocalDateTime recordedAt;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    public VitalReading() {}

    // ✅ Getters

    public Long getId() {
        return id;
    }

    public Integer getHeartRate() {
        return heartRate;
    }

    public Integer getSpo2() {
        return spo2;
    }

    public Integer getSteps() {
        return steps;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public Patient getPatient() {
        return patient;
    }

    // ✅ Setters

    public void setHeartRate(Integer heartRate) {
        this.heartRate = heartRate;
    }

    public void setSpo2(Integer spo2) {
        this.spo2 = spo2;
    }

    public void setSteps(Integer steps) {
        this.steps = steps;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}