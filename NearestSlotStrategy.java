package strategy;

import model.ParkingSlot;
import model.VehicleType;
import java.util.List;
import java.util.Optional;

public class NearestSlotStrategy implements SlotAllocationStrategy {
    @Override
    public Optional<ParkingSlot> findSlot(List<ParkingSlot> slots, VehicleType vehicleType) {
        return slots.stream()
                .filter(slot -> !slot.isOccupied() && slot.getSupportedType() == vehicleType)
                .findFirst();
    }
}