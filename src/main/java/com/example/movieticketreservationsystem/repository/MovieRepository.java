package com.example.movieticketreservationsystem.repository;

import com.example.movieticketreservationsystem.entites.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<MovieEntity,Long> {
}
