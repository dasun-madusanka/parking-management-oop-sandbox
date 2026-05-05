package com.example.parking.entity;

import jakarta.persistence.Entity;

@Entity
public class Truck extends Vehicle {

    public Truck() {}

    public Truck(String licensePlate) {
        super(licensePlate);
    }
}