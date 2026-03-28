package com.example.movieticketreservationsystem.controller;

import com.example.movieticketreservationsystem.dto.CreateMovieRequest;
import com.example.movieticketreservationsystem.entites.MovieEntity;
import com.example.movieticketreservationsystem.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createMovie(@RequestBody CreateMovieRequest request) {
        movieService.createMovie(request);
    }

    @GetMapping
    public List<MovieEntity> getAllMovies() {
        return movieService.getAllMovies();
    }
}

