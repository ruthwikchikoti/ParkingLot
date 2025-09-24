package vehicles;

import enums.VehicleType;

public class ElectricBike extends Vehicle {
    public ElectricBike(String licensePlate) {
        super(licensePlate, VehicleType.ELECTRIC_BIKE);
    }
    
    @Override
    public boolean needsCharging() {
        return true;
    }
}