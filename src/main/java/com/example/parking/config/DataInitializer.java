package com.example.parking.config;

import com.example.parking.entity.ParkingLot;
import com.example.parking.repository.ParkingLotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(ParkingLotRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new ParkingLot());
            }
        };
    }
}