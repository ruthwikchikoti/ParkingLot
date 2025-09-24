package vehicles;

import enums.VehicleType;

public class ElectricCar extends Vehicle {
    public ElectricCar(String licensePlate) {
        super(licensePlate, VehicleType.ELECTRIC_CAR);
    }
    
    @Override
    public boolean needsCharging() {
        return true;
    }
}