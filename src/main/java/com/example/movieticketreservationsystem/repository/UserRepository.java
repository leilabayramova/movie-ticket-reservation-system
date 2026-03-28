package com.example.movieticketreservationsystem.repository;

import com.example.movieticketreservationsystem.entites.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
