package com.example.parking.entity;

import jakarta.persistence.Entity;

@Entity
public class Motorcycle extends Vehicle {

    public Motorcycle() {}

    public Motorcycle(String licensePlate) {
        super(licensePlate);
    }
}