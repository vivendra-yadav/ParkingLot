# Parking Lot Management System

Low-Level Design of a Parking Lot management system in Java focusing on foundational OOP and Design Patterns (Strategy Pattern).

## Key Features
- **Vehicle Entry & Exit:** Manages vehicle check-in, ticket generation, and exit flows via `ParkingLotService`
- **Slot Allocation:** Uses `SlotAllocationStrategy` (`NearestSlotStrategy`) to assign available parking spots
- **Fee Calculation:** Pluggable `FeeCalculationStrategy` (`HourlyFeeStrategy`) for flexible billing

## Project Structure
- `Vehicle.java`, `VehicleType.java` – Vehicle models and types
- `ParkingSlot.java`, `Ticket.java` – Slot and ticket entities
- `SlotAllocationStrategy.java`, `NearestSlotStrategy.java` – Strategy pattern for slot allocation
- `FeeCalculationStrategy.java`, `HourlyFeeStrategy.java` – Strategy pattern for fee calculation
- `ParkingLotService.java` – Core service managing entry, allocation, and exit
- `Main.java` – Console runner

## How to Run
```bash
javac *.java && java Main
