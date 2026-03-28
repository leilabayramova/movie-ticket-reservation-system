package com.example.movieticketreservationsystem.controller;
import com.example.movieticketreservationsystem.dto.CreateReservationRequest;
import com.example.movieticketreservationsystem.dto.ReservationResponse;
import com.example.movieticketreservationsystem.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponse createReservation(@RequestBody CreateReservationRequest request) {
        return reservationService.createReservation(request);
    }

    @PatchMapping("/{reservationId}/approve")
    public ReservationResponse approveReservation(@PathVariable Long reservationId,
                                                  @RequestParam Long adminId) {
        return reservationService.approveReservation(adminId, reservationId);
    }
}
