//package com.carematrix.backend.service;
//
//import com.carematrix.backend.entity.Patient;
//import com.carematrix.backend.entity.VitalReading;
//import com.carematrix.backend.repository.PatientRepository;
//import com.carematrix.backend.repository.VitalReadingRepository;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Random;
//
//@Service
//public class VitalSimulatorService {
//
//    private final PatientRepository patientRepository;
//    private final VitalReadingRepository vitalReadingRepository;
//    private final Random random = new Random();
//
//    public VitalSimulatorService(PatientRepository patientRepository,
//                                 VitalReadingRepository vitalReadingRepository) {
//        this.patientRepository = patientRepository;
//        this.vitalReadingRepository = vitalReadingRepository;
//    }
//
//    @Scheduled(fixedRate = 5000) // every 5 seconds
//    public void generateVitals() {
//
//        List<Patient> patients = patientRepository.findAll();
//
//        for (Patient patient : patients) {
//
//            VitalReading reading = new VitalReading();
//
//            reading.setPatient(patient);
//
//            // Random heart rate 60 - 140
//            int heartRate;
//
//            if (patient.getId() == 4L) {
//                heartRate = 110 + random.nextInt(30); // critical patient
//            } else if (patient.getId() == 3L) {
//                heartRate = 60 + random.nextInt(15); // athlete
//            } else {
//                heartRate = 75 + random.nextInt(25); // normal
//            }
//
//            reading.setHeartRate(heartRate);
//            reading.setSpo2(90 + random.nextInt(10));
//            reading.setSteps(random.nextInt(2000));
//            reading.setRecordedAt(LocalDateTime.now());
//
//            vitalReadingRepository.save(reading);
//        }
//
//        System.out.println("Simulated vitals inserted at " + LocalDateTime.now());
//    }
//}
//----Another one
package com.carematrix.backend.service;

import com.carematrix.backend.entity.Patient;
import com.carematrix.backend.entity.VitalReading;
import com.carematrix.backend.repository.PatientRepository;
import com.carematrix.backend.repository.VitalReadingRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import com.carematrix.backend.entity.Alert;
import com.carematrix.backend.entity.AlertStatus;
import com.carematrix.backend.repository.AlertRepository;
@Service
public class VitalSimulatorService {

    private final PatientRepository patientRepository;
    private final VitalReadingRepository vitalReadingRepository;
    private final Random random = new Random();
    private final AlertRepository alertRepository;
    public VitalSimulatorService(PatientRepository patientRepository,
                                 VitalReadingRepository vitalReadingRepository,
                                 AlertRepository alertRepository) {
        this.patientRepository = patientRepository;
        this.vitalReadingRepository = vitalReadingRepository;
        this.alertRepository = alertRepository;
    }

    @Scheduled(fixedRate = 5000) // Runs every 5 seconds
    public void generateVitals() {

        List<Patient> patients = patientRepository.findAll();

        for (Patient patient : patients) {

            VitalReading reading = new VitalReading();
            reading.setPatient(patient);

            int heartRate;

            if (patient.getId() == 4L) {
                // Critical patient
                heartRate = 115 + random.nextInt(25); // 115–140
            }
            else if (patient.getId() == 3L) {
                // Athlete
                heartRate = 55 + random.nextInt(15); // 55–70
            }
            else {
                // Normal patient
                heartRate = 75 + random.nextInt(25); // 75–100
            }// 60–140
            if (heartRate > 120) {
                Alert alert = new Alert();
                alert.setPatient(patient);
                alert.setMessage("High Heart Rate: " + heartRate);
                alert.setStatus(AlertStatus.ACTIVE);
                alert.setCreatedAt(LocalDateTime.now());

                alertRepository.save(alert);
            }
            reading.setHeartRate(heartRate);
            reading.setSpo2(90 + random.nextInt(10));
            reading.setSteps(random.nextInt(2000));
            reading.setRecordedAt(LocalDateTime.now());

            vitalReadingRepository.save(reading);
        }

        System.out.println("Simulated vitals inserted at " + LocalDateTime.now());
    }
}