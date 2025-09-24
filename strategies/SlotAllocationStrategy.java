package strategies;

import java.util.List;
import models.ParkingSpot;
import enums.VehicleType;

public interface SlotAllocationStrategy {
    ParkingSpot findSpot(List<ParkingSpot> spots, VehicleType vehicleType, int gateId);
}