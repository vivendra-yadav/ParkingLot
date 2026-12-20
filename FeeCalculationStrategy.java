package strategy;

import model.Ticket;
import java.time.LocalDateTime;

public interface FeeCalculationStrategy {
    double calculateFee(Ticket ticket, LocalDateTime exitTime);
}