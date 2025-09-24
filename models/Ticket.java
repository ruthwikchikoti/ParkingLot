package models;

import java.time.LocalDateTime;
import enums.VehicleType;
import vehicles.Vehicle;

public class Ticket {
    private String id;
    private String vehicleLicensePlate;
    private VehicleType vehicleType;
    private String spotId;
    private int entryGateId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private boolean usedCharging;
    
    public Ticket(String id, Vehicle vehicle, String spotId, int entryGateId) {
        this.id = id;
        this.vehicleLicensePlate = vehicle.getLicensePlate();
        this.vehicleType = vehicle.getType();
        this.spotId = spotId;
        this.entryGateId = entryGateId;
        this.entryTime = LocalDateTime.now();
        this.usedCharging = vehicle.needsCharging();
    }
    
    public String getId() {
        return id;
    }
    
    public String getVehicleLicensePlate() {
        return vehicleLicensePlate;
    }
    
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
    public String getSpotId() {
        return spotId;
    }
    
    public int getEntryGateId() {
        return entryGateId;
    }
    
    public LocalDateTime getEntryTime() {
        return entryTime;
    }
    
    public LocalDateTime getExitTime() {
        return exitTime;
    }
    
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
    
    public boolean usedCharging() {
        return usedCharging;
    }
    
    public long getDurationInMinutes() {
        if (exitTime == null) {
            return java.time.Duration.between(entryTime, LocalDateTime.now()).toMinutes();
        }
        return java.time.Duration.between(entryTime, exitTime).toMinutes();
    }
}