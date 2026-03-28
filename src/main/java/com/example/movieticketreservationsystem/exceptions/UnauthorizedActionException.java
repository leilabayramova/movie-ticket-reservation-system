package com.example.movieticketreservationsystem.exceptions;

public class UnauthorizedActionException  extends RuntimeException {

    public UnauthorizedActionException(String message) {
        super(message);
    }
}
