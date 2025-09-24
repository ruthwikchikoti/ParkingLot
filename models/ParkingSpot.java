package models;

import java.util.Map;
import java.util.HashMap;
import enums.SpotType;
import enums.SpotStatus;
import enums.VehicleType;
import vehicles.Vehicle;

public class ParkingSpot {
    private String id;
    private SpotType type;
    private SpotStatus status;
    private boolean hasCharging;
    private Vehicle parkedVehicle;
    private int floor;
    private Map<Integer, Double> distanceFromGates;
    
    public ParkingSpot(String id, SpotType type, int floor, boolean hasCharging) {
        this.id = id;
        this.type = type;
        this.floor = floor;
        this.hasCharging = hasCharging;
        this.status = SpotStatus.AVAILABLE;
        this.distanceFromGates = new HashMap<>();
    }
    
    public String getId() {
        return id;
    }
    
    public SpotType getType() {
        return type;
    }
    
    public SpotStatus getStatus() {
        return status;
    }
    
    public void setStatus(SpotStatus status) {
        this.status = status;
    }
    
    public boolean hasCharging() {
        return hasCharging;
    }
    
    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
    
    public void setParkedVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }
    
    public int getFloor() {
        return floor;
    }
    
    public void setDistanceFromGate(int gateId, double distance) {
        distanceFromGates.put(gateId, distance);
    }
    
    public double getDistanceFromGate(int gateId) {
        return distanceFromGates.getOrDefault(gateId, Double.MAX_VALUE);
    }
    
    public boolean isAvailable() {
        return status == SpotStatus.AVAILABLE;
    }
    
    public boolean canAccommodate(VehicleType vehicleType) {
        return type.canAccommodate(vehicleType);
    }
}