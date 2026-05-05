package com.example.parking.service;

import com.example.parking.entity.*;
import com.example.parking.repository.*;
import org.springframework.stereotype.Service;

@Service
public class EntryService {

    private final TicketRepository ticketRepository;
    private final ParkingLotRepository parkingLotRepository;

    public EntryService(TicketRepository ticketRepository,
                        ParkingLotRepository parkingLotRepository) {
        this.ticketRepository = ticketRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {

        ParkingLot lot = parkingLotRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("ParkingLot not found"));

        ParkingSpot spot = lot.findAvailableSpot();

        if (spot == null) {
            throw new RuntimeException("No parking spots available");
        }

        spot.occupy();

        // ASSOCIATION: Ticket does NOT create vehicle or spot
        ParkingTicket ticket = new ParkingTicket(vehicle, spot);

        return ticketRepository.save(ticket);
    }
}