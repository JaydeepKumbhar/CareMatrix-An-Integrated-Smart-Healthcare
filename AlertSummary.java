package com.carematrix.backend.dto;

import java.time.LocalDateTime;

public class AlertSummary {

    private String patientName;
    private String message;
    private LocalDateTime createdAt;

    public AlertSummary(String patientName, String message, LocalDateTime createdAt) {
        this.patientName = patientName;
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getPatientName() { return patientName; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
