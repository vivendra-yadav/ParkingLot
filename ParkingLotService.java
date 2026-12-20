package service;

import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import strategy.FeeCalculationStrategy;
import strategy.SlotAllocationStrategy;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class ParkingLotService {
    private final List<ParkingSlot> slots;
    private final SlotAllocationStrategy allocationStrategy;
    private final FeeCalculationStrategy feeStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLotService(
            List<ParkingSlot> slots,
            SlotAllocationStrategy allocationStrategy,
            FeeCalculationStrategy feeStrategy
    ) {
        this.slots = slots;
        this.allocationStrategy = allocationStrategy;
        this.feeStrategy = feeStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        Optional<ParkingSlot> optionalSlot = allocationStrategy.findSlot(slots, vehicle.getType());
        if (optionalSlot.isEmpty()) {
            throw new IllegalStateException("No available slot for " + vehicle.getType());
        }

        ParkingSlot slot = optionalSlot.get();
        slot.park(vehicle);

        String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Ticket ticket = new Ticket(ticketId, vehicle, slot, LocalDateTime.now());
        activeTickets.put(ticketId, ticket);

        return ticket;
    }

    public double unparkVehicle(String ticketId, LocalDateTime exitTime) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
        }

        double fee = feeStrategy.calculateFee(ticket, exitTime);
        ticket.getSlot().unpark();
        return fee;
    }

    public long getAvailableSlotCount() {
        return slots.stream().filter(slot -> !slot.isOccupied()).count();
    }
}