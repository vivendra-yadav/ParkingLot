package strategy;

import model.Ticket;
import model.VehicleType;
import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements FeeCalculationStrategy {
    @Override
    public double calculateFee(Ticket ticket, LocalDateTime exitTime) {
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long hours = Math.max(1, (long) Math.ceil(minutes / 60.0));

        VehicleType type = ticket.getVehicle().getType();
        double ratePerHour = switch (type) {
            case BIKE -> 20.0;
            case CAR -> 50.0;
            case TRUCK -> 100.0;
        };

        return hours * ratePerHour;
    }
}