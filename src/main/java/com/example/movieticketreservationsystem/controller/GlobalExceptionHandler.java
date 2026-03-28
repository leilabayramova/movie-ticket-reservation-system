package com.example.movieticketreservationsystem.controller;

import com.example.movieticketreservationsystem.exceptions.BusinessException;
import com.example.movieticketreservationsystem.exceptions.NotFoundException;
import com.example.movieticketreservationsystem.exceptions.UnauthorizedActionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(NotFoundException.class)
    public ErrorResponse handleException(NotFoundException ex) {
        return new ErrorResponse(ex.getMessage(), "not.found");
    }

    @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler(BusinessException.class)
    public ErrorResponse handleException(BusinessException ex) {
        return new ErrorResponse(ex.getMessage(), "business.exception");
    }

    @ResponseStatus(FORBIDDEN)
    @ExceptionHandler(UnauthorizedActionException.class)
    public ErrorResponse handleException(UnauthorizedActionException ex) {
        return new ErrorResponse(ex.getMessage(), "unauthorized.action");
    }
}
