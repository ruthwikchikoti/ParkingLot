package strategies;

import java.util.List;
import models.ParkingSpot;
import enums.VehicleType;

public class NearestSlotAllocationStrategy implements SlotAllocationStrategy {
    
    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots, VehicleType vehicleType, int gateId) {
        return spots.stream()
            .filter(spot -> spot.isAvailable())
            .filter(spot -> spot.canAccommodate(vehicleType))
            .filter(spot -> !vehicleType.toString().contains("ELECTRIC") || spot.hasCharging())
            .sorted((s1, s2) -> Double.compare(s1.getDistanceFromGate(gateId), s2.getDistanceFromGate(gateId)))
            .findFirst()
            .orElse(null);
    }
}