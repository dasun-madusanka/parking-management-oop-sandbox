package com.example.parking.controller;

import com.example.parking.entity.*;
import com.example.parking.service.EntryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entry")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping("/car")
    public ParkingTicket parkCar(@RequestParam String plate) {
        return entryService.parkVehicle(new Car(plate));
    }

    @PostMapping("/motorcycle")
    public ParkingTicket parkMotorcycle(@RequestParam String plate) {
        return entryService.parkVehicle(new Motorcycle(plate));
    }

    @PostMapping("/truck")
    public ParkingTicket parkTruck(@RequestParam String plate) {
        return entryService.parkVehicle(new Truck(plate));
    }
}