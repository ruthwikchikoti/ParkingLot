import java.util.*;
import java.time.LocalDateTime;
import models.ParkingSpot;
import models.Gate;
import models.Ticket;
import vehicles.Vehicle;
import enums.VehicleType;
import enums.SpotStatus;
import strategies.SlotAllocationStrategy;
import strategies.PricingStrategy;
import strategies.NearestSlotAllocationStrategy;
import strategies.StandardPricingStrategy;

public class ParkingLot {
    private String name;
    private int floors;
    private List<ParkingSpot> allSpots;
    private List<Gate> gates;
    private Map<Integer, List<ParkingSpot>> gateSpotLists;
    private Map<String, Ticket> activeTickets;
    private SlotAllocationStrategy allocationStrategy;
    private PricingStrategy pricingStrategy;
    private int ticketCounter;
    
    public ParkingLot(String name, int floors) {
        this.name = name;
        this.floors = floors;
        this.allSpots = new ArrayList<>();
        this.gates = new ArrayList<>();
        this.gateSpotLists = new HashMap<>();
        this.activeTickets = new HashMap<>();
        this.allocationStrategy = new NearestSlotAllocationStrategy();
        this.pricingStrategy = new StandardPricingStrategy();
        this.ticketCounter = 1;
    }
    
    public void addGate(Gate gate) {
        gates.add(gate);
        gateSpotLists.put(gate.getId(), new ArrayList<>());
    }
    
    public void addSpot(ParkingSpot spot) {
        allSpots.add(spot);
        
        for (Gate gate : gates) {
            gateSpotLists.get(gate.getId()).add(spot);
        }
        
        updateGateSpotLists();
    }
    
    public Ticket parkVehicle(Vehicle vehicle, int entryGateId) {
        Gate entryGate = gates.stream()
            .filter(g -> g.getId() == entryGateId && g.isEntry())
            .findFirst()
            .orElse(null);
            
        if (entryGate == null) {
            return null;
        }
        
        List<ParkingSpot> gateSpots = gateSpotLists.get(entryGateId);
        ParkingSpot availableSpot = allocationStrategy.findSpot(gateSpots, vehicle.getType(), entryGateId);
        
        if (availableSpot == null) {
            return null;
        }
        
        availableSpot.setStatus(SpotStatus.OCCUPIED);
        availableSpot.setParkedVehicle(vehicle);
        
        String ticketId = "T" + String.format("%04d", ticketCounter++);
        Ticket ticket = new Ticket(ticketId, vehicle, availableSpot.getId(), entryGateId);
        activeTickets.put(ticketId, ticket);
        
        updateSpotStatusInAllLists(availableSpot);
        
        return ticket;
    }
    
    public double exitVehicle(String ticketId, int exitGateId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            return -1;
        }
        
        Gate exitGate = gates.stream()
            .filter(g -> g.getId() == exitGateId && g.isExit())
            .findFirst()
            .orElse(null);
            
        if (exitGate == null) {
            return -1;
        }
        
        ParkingSpot spot = findSpotById(ticket.getSpotId());
        if (spot == null) {
            return -1;
        }
        
        ticket.setExitTime(LocalDateTime.now());
        spot.setStatus(SpotStatus.AVAILABLE);
        spot.setParkedVehicle(null);
        
        double price = pricingStrategy.calculatePrice(spot.getType(), ticket.getDurationInMinutes(), ticket.usedCharging());
        
        activeTickets.remove(ticketId);
        updateSpotStatusInAllLists(spot);
        
        return price;
    }
    
    private void updateSpotStatusInAllLists(ParkingSpot spot) {
        for (List<ParkingSpot> spotList : gateSpotLists.values()) {
            for (int i = 0; i < spotList.size(); i++) {
                if (spotList.get(i).getId().equals(spot.getId())) {
                    spotList.set(i, spot);
                    break;
                }
            }
        }
    }
    
    private void updateGateSpotLists() {
        for (Map.Entry<Integer, List<ParkingSpot>> entry : gateSpotLists.entrySet()) {
            int gateId = entry.getKey();
            List<ParkingSpot> spots = entry.getValue();
            
            spots.sort((s1, s2) -> Double.compare(s1.getDistanceFromGate(gateId), s2.getDistanceFromGate(gateId)));
        }
    }
    
    private ParkingSpot findSpotById(String spotId) {
        return allSpots.stream()
            .filter(spot -> spot.getId().equals(spotId))
            .findFirst()
            .orElse(null);
    }
    
    public ParkingSpot findNearestAvailableSpot(int gateId, VehicleType vehicleType) {
        List<ParkingSpot> gateSpots = gateSpotLists.get(gateId);
        return allocationStrategy.findSpot(gateSpots, vehicleType, gateId);
    }
    
    public void setAllocationStrategy(SlotAllocationStrategy strategy) {
        this.allocationStrategy = strategy;
    }
    
    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }
    
    public String getStatus() {
        long availableSpots = allSpots.stream().filter(ParkingSpot::isAvailable).count();
        long occupiedSpots = allSpots.stream().filter(s -> s.getStatus() == SpotStatus.OCCUPIED).count();
        
        return String.format("Total Spots: %d, Available: %d, Occupied: %d", 
                             allSpots.size(), availableSpots, occupiedSpots);
    }
}