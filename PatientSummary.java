package com.carematrix.backend.dto;

import java.time.LocalDateTime;

public class PatientSummary {

    private Long patientId;
    private String patientName;
    private String status;
    private LocalDateTime lastRecordedAt;
    private Integer riskScore;

    public PatientSummary(Long patientId,
                          String patientName,
                          String status,
                          LocalDateTime lastRecordedAt,
                          Integer riskScore) {

        this.patientId = patientId;
        this.patientName = patientName;
        this.status = status;
        this.lastRecordedAt = lastRecordedAt;
        this.riskScore = riskScore;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getLastRecordedAt() {
        return lastRecordedAt;
    }

    public Integer getRiskScore() {
        return riskScore;
    }
}
