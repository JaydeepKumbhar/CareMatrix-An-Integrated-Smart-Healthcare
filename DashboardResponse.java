package com.carematrix.backend.dto;

import java.util.List;

public class DashboardResponse {

    private Long totalPatients;
    private Long totalCritical;
    private Long activeAlerts;
    private List<PatientSummary> patientSummaries;
    private List<AlertSummary> activeAlertList;

    public DashboardResponse(Long totalPatients,
                             Long totalCritical,
                             Long activeAlerts,
                             List<PatientSummary> patientSummaries,
                             List<AlertSummary> activeAlertList) {
        this.totalPatients = totalPatients;
        this.totalCritical = totalCritical;
        this.activeAlerts = activeAlerts;
        this.patientSummaries = patientSummaries;
        this.activeAlertList = activeAlertList;
    }

    // ✅ Getters (VERY IMPORTANT for JSON serialization)

    public Long getTotalPatients() {
        return totalPatients;
    }

    public Long getTotalCritical() {
        return totalCritical;
    }

    public Long getActiveAlerts() {
        return activeAlerts;
    }

    public List<PatientSummary> getPatientSummaries() {
        return patientSummaries;
    }

    public List<AlertSummary> getActiveAlertList() {
        return activeAlertList;
    }
}