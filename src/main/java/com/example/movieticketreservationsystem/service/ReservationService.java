package com.example.movieticketreservationsystem.service;

import com.example.movieticketreservationsystem.dto.CreateReservationRequest;
import com.example.movieticketreservationsystem.dto.ReservationResponse;
import com.example.movieticketreservationsystem.entites.*;
import com.example.movieticketreservationsystem.exceptions.BusinessException;
import com.example.movieticketreservationsystem.exceptions.NotFoundException;
import com.example.movieticketreservationsystem.exceptions.UnauthorizedActionException;
import com.example.movieticketreservationsystem.mapper.ReservationMapper;
import com.example.movieticketreservationsystem.repository.MovieRepository;
import com.example.movieticketreservationsystem.repository.ReservationRepository;
import com.example.movieticketreservationsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final ReservationMapper reservationMapper;

    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        if (request.getUserId() == null) {
            throw new BusinessException("User id is required");
        }

        if (request.getMovieId() == null) {
            throw new BusinessException("Movie id is required");
        }

        UserEntity user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found"));

        MovieEntity movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new NotFoundException("Movie not found"));

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new BusinessException("User is not active");
        }

        if (movie.getAvailableSeats() == null || movie.getAvailableSeats() <= 0) {
            throw new BusinessException("Movie does not have available seats");
        }

        long approvedReservationsCount = reservationRepository.countByUserIdAndStatus(
                user.getId(),
                ReservationStatus.APPROVED
        );

        if (approvedReservationsCount >= 5) {
            throw new BusinessException("User can have maximum 5 approved reservations");
        }

        ReservationEntity reservation = new ReservationEntity();
        reservation.setUser(user);
        reservation.setMovie(movie);
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setCreatedAt(LocalDateTime.now());

        reservationRepository.save(reservation);

        return reservationMapper.toResponse(reservation);
    }

    @Transactional
    public ReservationResponse approveReservation(Long adminId, Long reservationId) {
        UserEntity admin = userRepository.findById(adminId)
                .orElseThrow(() -> new NotFoundException("Admin not found"));

        if (!UserRole.ADMIN.equalsIgnoreCase(admin.getRole())) {
            throw new UnauthorizedActionException("Only admin can approve reservations");
        }

        ReservationEntity reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new NotFoundException("Reservation not found"));

        if (ReservationStatus.APPROVED.equalsIgnoreCase(reservation.getStatus())) {
            throw new BusinessException("Reservation is already approved");
        }

        MovieEntity movie = reservation.getMovie();

        if (movie.getAvailableSeats() == null || movie.getAvailableSeats() <= 0) {
            throw new BusinessException("No available seats left");
        }

        movie.setAvailableSeats(movie.getAvailableSeats() - 1);
        reservation.setStatus(ReservationStatus.APPROVED);
        reservation.setApprovedAt(LocalDateTime.now());

        reservationRepository.save(reservation);

        return reservationMapper.toResponse(reservation);
    }
}
