package enums;

public enum SpotType {
    BIKE(1),
    COMPACT(2),
    REGULAR(3),
    LARGE(4);
    
    private final int size;
    
    SpotType(int size) {
        this.size = size;
    }
    
    public int getSize() {
        return size;
    }
    
    public boolean canAccommodate(VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE:
            case ELECTRIC_BIKE:
                return this.size >= 1;
            case CAR:
            case ELECTRIC_CAR:
                return this.size >= 2;
            case TRUCK:
                return this.size >= 4;
            default:
                return false;
        }
    }
}