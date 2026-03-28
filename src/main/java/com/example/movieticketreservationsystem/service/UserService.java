package com.example.movieticketreservationsystem.service;

import com.example.movieticketreservationsystem.dto.CreateUserRequest;
import com.example.movieticketreservationsystem.entites.UserEntity;
import com.example.movieticketreservationsystem.exceptions.BusinessException;
import com.example.movieticketreservationsystem.exceptions.NotFoundException;
import com.example.movieticketreservationsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public void createUser(CreateUserRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new BusinessException("User name is required");
        }

        if (request.getRole() == null || request.getRole().isBlank()) {
            throw new BusinessException("User role is required");
        }

        if (request.getActive() == null) {
            throw new BusinessException("User active status is required");
        }

        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setRole(request.getRole());
        user.setActive(request.getActive());
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);
    }

    public void activateUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        user.setActive(true);
        userRepository.save(user);
    }

    public void deactivateUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        user.setActive(false);
        userRepository.save(user);
    }


}
