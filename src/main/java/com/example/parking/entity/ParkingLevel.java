package com.example.parking.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ParkingLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ParkingSpot> spots = new ArrayList<>();

    public ParkingLevel() {
        // COMPOSITION: Level creates its own spots
        for (int i = 0; i < 10; i++) {
            spots.add(new ParkingSpot());
        }
    }

    public ParkingSpot findAvailableSpot() {
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) {
                return spot;
            }
        }
        return null;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }
}