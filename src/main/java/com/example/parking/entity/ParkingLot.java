package com.example.parking.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ParkingLot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ParkingLevel> levels = new ArrayList<>();

    public ParkingLot() {
        // COMPOSITION: Lot creates its own levels
        for (int i = 0; i < 3; i++) {
            levels.add(new ParkingLevel());
        }
    }

    public ParkingSpot findAvailableSpot() {
        for (ParkingLevel level : levels) {
            ParkingSpot spot = level.findAvailableSpot();
            if (spot != null) {
                return spot;
            }
        }
        return null;
    }
}