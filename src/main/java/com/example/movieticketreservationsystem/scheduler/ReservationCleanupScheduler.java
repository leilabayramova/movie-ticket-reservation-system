package com.example.movieticketreservationsystem.scheduler;
import com.example.movieticketreservationsystem.entites.ReservationStatus;
import com.example.movieticketreservationsystem.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationCleanupScheduler {

    private final ReservationRepository reservationRepository;
    @Scheduled(fixedRate = 600000)
    @Transactional
    public void deleteExpiredPendingReservations() {
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

        var expiredReservations = reservationRepository.findByStatusAndCreatedAtBefore(
                ReservationStatus.PENDING,
                oneHourAgo
        );

        if (!expiredReservations.isEmpty()) {
            reservationRepository.deleteAll(expiredReservations);
        }

    }
}