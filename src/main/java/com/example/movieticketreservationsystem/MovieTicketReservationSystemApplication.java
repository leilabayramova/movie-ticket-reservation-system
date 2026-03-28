package com.example.movieticketreservationsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MovieTicketReservationSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieTicketReservationSystemApplication.class, args);
    }

}
