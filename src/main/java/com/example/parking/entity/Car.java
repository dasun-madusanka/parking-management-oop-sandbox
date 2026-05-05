package com.example.parking.entity;

import jakarta.persistence.Entity;

@Entity
public class Car extends Vehicle {

    public Car() {}

    public Car(String licensePlate) {
        super(licensePlate);
    }
}