package com.carematrix.backend.scheduler;

import com.carematrix.backend.repository.VitalReadingRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class VitalCleanupScheduler {

    private final VitalReadingRepository vitalReadingRepository;

    public VitalCleanupScheduler(VitalReadingRepository vitalReadingRepository) {
        this.vitalReadingRepository = vitalReadingRepository;
    }

    // Runs every 1 hour
    @Scheduled(fixedRate = 60 * 60 * 1000)
    public void cleanupOldVitals() {

        LocalDateTime twelveHoursAgo = LocalDateTime.now().minusHours(12);

        vitalReadingRepository.deleteAll(
                vitalReadingRepository.findAll().stream()
                        .filter(v -> v.getRecordedAt() != null &&
                                v.getRecordedAt().isBefore(twelveHoursAgo))
                        .toList()
        );

        System.out.println("Old vitals cleaned at " + LocalDateTime.now());
    }
}