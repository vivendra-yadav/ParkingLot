package model;

public class ParkingSlot {
    private final int slotId;
    private final int floor;
    private final VehicleType supportedType;
    private boolean occupied;
    private Vehicle currentVehicle;

    public ParkingSlot(int slotId, int floor, VehicleType supportedType) {
        this.slotId = slotId;
        this.floor = floor;
        this.supportedType = supportedType;
        this.occupied = false;
    }

    public int getSlotId() {
        return slotId;
    }

    public int getFloor() {
        return floor;
    }

    public VehicleType getSupportedType() {
        return supportedType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void park(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.occupied = true;
    }

    public void unpark() {
        this.currentVehicle = null;
        this.occupied = false;
    }
}