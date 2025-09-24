import models.Gate;
import models.ParkingSpot;
import models.Ticket;
import vehicles.Vehicle;
import vehicles.Car;
import vehicles.Bike;
import vehicles.ElectricCar;
import enums.SpotType;
import enums.VehicleType;

public class Demo {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot("City Mall Parking", 3);
        
        Gate gate1 = new Gate(1, "North Gate", true, true);
        Gate gate2 = new Gate(2, "South Gate", true, true);
        
        parkingLot.addGate(gate1);
        parkingLot.addGate(gate2);
        
        for (int floor = 1; floor <= 3; floor++) {
            for (int i = 1; i <= 10; i++) {
                String spotId = "F" + floor + "S" + String.format("%02d", i);
                SpotType type = (i <= 3) ? SpotType.BIKE : 
                               (i <= 7) ? SpotType.COMPACT : SpotType.REGULAR;
                boolean hasCharging = (i % 4 == 0);
                
                ParkingSpot spot = new ParkingSpot(spotId, type, floor, hasCharging);
                
                spot.setDistanceFromGate(1, Math.random() * 100 + floor * 20);
                spot.setDistanceFromGate(2, Math.random() * 100 + floor * 15);
                
                parkingLot.addSpot(spot);
            }
        }
        
        System.out.println("Parking Lot Setup Complete!");
        System.out.println(parkingLot.getStatus());
        
        Vehicle car1 = new Car("ABC123");
        Vehicle eCar1 = new ElectricCar("XYZ789");
        Vehicle bike1 = new Bike("BIKE001");
        
        System.out.println("\n--- Parking Vehicles ---");
        
        Ticket ticket1 = parkingLot.parkVehicle(car1, 1);
        if (ticket1 != null) {
            System.out.println("Car parked: " + ticket1.getId() + " at spot " + ticket1.getSpotId());
        }
        
        Ticket ticket2 = parkingLot.parkVehicle(eCar1, 2);
        if (ticket2 != null) {
            System.out.println("Electric Car parked: " + ticket2.getId() + " at spot " + ticket2.getSpotId());
        }
        
        Ticket ticket3 = parkingLot.parkVehicle(bike1, 1);
        if (ticket3 != null) {
            System.out.println("Bike parked: " + ticket3.getId() + " at spot " + ticket3.getSpotId());
        }
        
        System.out.println("\n" + parkingLot.getStatus());
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n--- Exiting Vehicles ---");
        
        if (ticket1 != null) {
            double price1 = parkingLot.exitVehicle(ticket1.getId(), 1);
            System.out.println("Car exit price: $" + String.format("%.2f", price1));
        }
        
        if (ticket2 != null) {
            double price2 = parkingLot.exitVehicle(ticket2.getId(), 2);
            System.out.println("Electric Car exit price: $" + String.format("%.2f", price2));
        }
        
        System.out.println("\n" + parkingLot.getStatus());
        
        ParkingSpot nearestSpot = parkingLot.findNearestAvailableSpot(1, VehicleType.CAR);
        if (nearestSpot != null) {
            System.out.println("\nNearest available spot from Gate 1 for car: " + nearestSpot.getId());
        }
    }
}