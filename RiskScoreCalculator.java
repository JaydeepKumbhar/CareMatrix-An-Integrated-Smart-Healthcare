package com.carematrix.backend.utils;

import com.carematrix.backend.entity.VitalReading;

public class RiskScoreCalculator {

    public static int calculateRiskScore(VitalReading reading) {

        int score = 0;

        // Heart Rate Risk
        if (reading.getHeartRate() != null) {
            int hr = reading.getHeartRate();

            if (hr > 130) score += 50;
            else if (hr > 120) score += 40;
            else if (hr < 50) score += 30;
        }

        // SpO2 Risk
        if (reading.getSpo2() != null) {
            int spo2 = reading.getSpo2();

            if (spo2 < 88) score += 60;
            else if (spo2 < 92) score += 40;
            else if (spo2 < 95) score += 20;
        }

        // Steps Risk (optional minor weight)
        if (reading.getSteps() != null) {
            int steps = reading.getSteps();

            if (steps < 100) score += 10;
        }

        return Math.min(score, 100);
    }

    public static String getRiskLevel(int score) {

        if (score >= 70) return "CRITICAL 🔴";
        if (score >= 40) return "WARNING 🟠";
        return "NORMAL 🟢";
    }
}