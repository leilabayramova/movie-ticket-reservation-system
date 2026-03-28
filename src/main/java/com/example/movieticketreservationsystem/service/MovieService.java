package com.example.movieticketreservationsystem.service;

import com.example.movieticketreservationsystem.dto.CreateMovieRequest;
import com.example.movieticketreservationsystem.entites.MovieEntity;
import com.example.movieticketreservationsystem.exceptions.BusinessException;
import com.example.movieticketreservationsystem.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class MovieService {
    public final MovieRepository movieRepository;
    public void createMovie(CreateMovieRequest request) {
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new BusinessException("Movie title is required");
        }

        if (request.getGenre() == null || request.getGenre().isBlank()) {
            throw new BusinessException("Movie genre is required");
        }

        if (request.getTotalSeats() == null || request.getTotalSeats() <= 0) {
            throw new BusinessException("Total seats must be greater than 0");
        }

        if (request.getAvailableSeats() == null || request.getAvailableSeats() < 0) {
            throw new BusinessException("Available seats is required");
        }

        if (request.getAvailableSeats() > request.getTotalSeats()) {
            throw new BusinessException("Available seats cannot be greater than total seats");
        }

        MovieEntity movie = new MovieEntity();
        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setTotalSeats(request.getTotalSeats());
        movie.setAvailableSeats(request.getAvailableSeats());
        movie.setCreatedAt(LocalDateTime.now());

        movieRepository.save(movie);
    }

    public List<MovieEntity> getAllMovies() {
        return movieRepository.findAll();
    }
}
