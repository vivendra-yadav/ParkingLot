import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import model.VehicleType;
import service.ParkingLotService;
import strategy.HourlyFeeStrategy;
import strategy.NearestSlotStrategy;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ParkingSlot> slots = List.of(
                new ParkingSlot(1, 1, VehicleType.BIKE),
                new ParkingSlot(2, 1, VehicleType.CAR),
                new ParkingSlot(3, 1, VehicleType.CAR),
                new ParkingSlot(4, 2, VehicleType.TRUCK)
        );

        ParkingLotService parkingLot = new ParkingLotService(
                slots,
                new NearestSlotStrategy(),
                new HourlyFeeStrategy()
        );

        System.out.println("Available slots initially: " + parkingLot.getAvailableSlotCount());

        // Entry
        Vehicle car = new Vehicle("UP32AB1234", VehicleType.CAR);
        Ticket carTicket = parkingLot.parkVehicle(car);
        System.out.println("Parked " + car.getLicensePlate()
                + " | Ticket: " + carTicket.getTicketId()
                + " | Floor: " + carTicket.getSlot().getFloor()
                + " | Slot: " + carTicket.getSlot().getSlotId());

        System.out.println("Available slots after entry: " + parkingLot.getAvailableSlotCount());

        // Exit after 2 hours (simulated)
        LocalDateTime exitTime = carTicket.getEntryTime().plusHours(2);
        double fee = parkingLot.unparkVehicle(carTicket.getTicketId(), exitTime);
        System.out.println("Exited " + car.getLicensePlate() + " | Parking Fee: Rs. " + fee);
        System.out.println("Available slots after exit: " + parkingLot.getAvailableSlotCount());
    }
}