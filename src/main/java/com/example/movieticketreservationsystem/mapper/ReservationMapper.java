package com.example.movieticketreservationsystem.mapper;

import com.example.movieticketreservationsystem.dto.ReservationResponse;
import com.example.movieticketreservationsystem.entites.ReservationEntity;
import org.springframework.stereotype.Service;

@Service
public class ReservationMapper {
    public ReservationResponse toResponse(ReservationEntity reservation) {
        ReservationResponse response = new ReservationResponse();
        response.setId(reservation.getId());
        response.setUserId(reservation.getUser().getId());
        response.setUserName(reservation.getUser().getName());
        response.setMovieId(reservation.getMovie().getId());
        response.setMovieTitle(reservation.getMovie().getTitle());
        response.setStatus(reservation.getStatus());
        response.setCreatedAt(reservation.getCreatedAt());
        response.setApprovedAt(reservation.getApprovedAt());
        return response;
    }
}
