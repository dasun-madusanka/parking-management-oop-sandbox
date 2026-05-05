# 🚗 Parking Management System

## About The Project
The Parking Management System is a robust Java Spring Boot backend designed to handle the ticketing, capacity tracking, and vehicle routing for a multi-level parking facility. This system enforces strict domain-driven design and layered architecture.

## System Architecture & Domain Rules

### 1. Vehicle Classification
The system categorizes all incoming traffic. A `Car`, a `Motorcycle`, and a `Truck` are specific types of `Vehicles`. Each type has different space requirements and pricing tiers.

### 2. Facility Structure
The core of the system is the `ParkingLot`. A `ParkingLot` physically contains multiple `ParkingLevel` zones. Furthermore, a `ParkingLevel` physically contains multiple `ParkingSpot` spaces. Because these are structural components of the building, a spot cannot exist without a level, and a level cannot exist without the lot. If a parking facility is demolished, its levels and spots are destroyed with it.

### 3. Ticketing and Entry
When a vehicle enters the facility, the system generates a `ParkingTicket`. The `ParkingTicket` links to the specific `Vehicle` and the assigned `ParkingSpot` for the duration of the stay.

## Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 3.x
* **Build Tool:** Maven
* **Database:** H2 In-Memory (Dev) / PostgreSQL (Prod)

## Getting Started

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* Maven 3.8+

### Installation
1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/parking-management-oop-sandbox.git](https://github.com/your-username/parking-management-oop-sandbox.git)