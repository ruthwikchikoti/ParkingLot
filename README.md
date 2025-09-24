## Project Structure

```
ParkingLot/
├── enums/              # Enum classes
│   ├── VehicleType.java
│   ├── SpotType.java
│   └── SpotStatus.java
├── vehicles/           # Vehicle classes
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Bike.java
│   ├── ElectricCar.java
│   └── ElectricBike.java
├── models/             # Data model classes
│   ├── ParkingSpot.java
│   ├── Ticket.java
│   └── Gate.java
├── strategies/         # Strategy pattern implementations
│   ├── SlotAllocationStrategy.java
│   ├── PricingStrategy.java
│   ├── NearestSlotAllocationStrategy.java
│   └── StandardPricingStrategy.java
├── ParkingLot.java     # Main management class
├── Demo.java           # Demo/test class
└── README.md
```


## UML Class Diagram

```
┌─────────────────┐
│   ParkingLot    │
├─────────────────┤
│ - name: String  │
│ - floors: int   │
│ - allSpots: List<ParkingSpot>│
│ - gates: List<Gate>│
│ - gateSpotLists: Map<Integer,List<ParkingSpot>>│
│ - activeTickets: Map<String,Ticket>│
│ - allocationStrategy: SlotAllocationStrategy│
│ - pricingStrategy: PricingStrategy│
├─────────────────┤
│ + addGate(Gate) │
│ + addSpot(ParkingSpot)│
│ + parkVehicle(Vehicle,int): Ticket│
│ + exitVehicle(String,int): double│
│ + getStatus(): String│
└─────────────────┘
         │
         │ uses
         ▼
┌─────────────────┐     ┌─────────────────┐
│SlotAllocation   │◄────┤ NearestSlot     │
│Strategy         │     │AllocationStrategy│
├─────────────────┤     ├─────────────────┤
│<<interface>>    │     │ + findSpot()    │
│+ findSpot()     │     └─────────────────┘
└─────────────────┘

┌─────────────────┐     ┌─────────────────┐
│PricingStrategy  │◄────┤ StandardPricing │
├─────────────────┤     │Strategy         │
│<<interface>>    │     ├─────────────────┤
│+ calculatePrice()│     │ + calculatePrice()│
└─────────────────┘     └─────────────────┘

┌─────────────────┐
│   ParkingSpot   │
├─────────────────┤
│ - id: String    │
│ - type: SpotType│
│ - status: SpotStatus│
│ - hasCharging: boolean│
│ - parkedVehicle: Vehicle│
│ - floor: int    │
│ - distanceFromGates: Map<Integer,Double>│
├─────────────────┤
│ + isAvailable() │
│ + canAccommodate()│
│ + getDistanceFromGate()│
└─────────────────┘

┌─────────────────┐           ┌─────────────────┐
│    Vehicle      │◄──────────┤      Car        │
├─────────────────┤           ├─────────────────┤
│ - licensePlate: String│     │ + needsCharging(): boolean│
│ - type: VehicleType│        └─────────────────┘
├─────────────────┤
│ + getLicensePlate()│        ┌─────────────────┐
│ + getType()     │◄──────────┤   ElectricCar   │
│ + needsCharging()│           ├─────────────────┤
└─────────────────┘           │ + needsCharging(): boolean│
         ▲                    └─────────────────┘
         │
         │                    ┌─────────────────┐
         └───────────────────►│      Bike       │
                              ├─────────────────┤
                              │ + needsCharging(): boolean│
                              └─────────────────┘
                              
                              ┌─────────────────┐
                              │  ElectricBike   │
                              ├─────────────────┤
                              │ + needsCharging(): boolean│
                              └─────────────────┘

┌─────────────────┐
│     Ticket      │
├─────────────────┤
│ - id: String    │
│ - vehicleLicensePlate: String│
│ - vehicleType: VehicleType│
│ - spotId: String│
│ - entryGateId: int│
│ - entryTime: LocalDateTime│
│ - exitTime: LocalDateTime│
│ - usedCharging: boolean│
├─────────────────┤
│ + getDurationInMinutes()│
└─────────────────┘

┌─────────────────┐
│      Gate       │
├─────────────────┤
│ - id: int       │
│ - location: String│
│ - isEntry: boolean│
│ - isExit: boolean│
├─────────────────┤
│ + getId(): int  │
│ + isEntry(): boolean│
│ + isExit(): boolean│
└─────────────────┘

ENUMS:
┌─────────────────┐
│   VehicleType   │
├─────────────────┤
│ BIKE            │
│ CAR             │
│ ELECTRIC_BIKE   │
│ ELECTRIC_CAR    │
│ TRUCK           │
└─────────────────┘

┌─────────────────┐
│    SpotType     │
├─────────────────┤
│ BIKE(1)         │
│ COMPACT(2)      │
│ REGULAR(3)      │
│ LARGE(4)        │
├─────────────────┤
│ + canAccommodate()│
└─────────────────┘

┌─────────────────┐
│   SpotStatus    │
├─────────────────┤
│ AVAILABLE       │
│ OCCUPIED        │
│ OUT_OF_SERVICE  │
└─────────────────┘
```

## Design Patterns Used

1. **Strategy Pattern**: For SlotAllocationStrategy and PricingStrategy
2. **Template Method**: In Vehicle abstract class
3. **Factory Pattern**: Could be extended for creating vehicles

## SOLID Principles

1. **Single Responsibility**: Each class has one clear purpose
2. **Open/Closed**: Easy to add new vehicle types or strategies
3. **Liskov Substitution**: All vehicle subclasses work interchangeably
4. **Interface Segregation**: Small, focused interfaces
5. **Dependency Inversion**: Depends on interfaces, not concrete classes

## Key Features

- **Distance-based allocation**: Spots sorted by distance from each gate
- **Electric vehicle support**: Charging spots with extra fees
- **Multi-gate system**: Separate entry and exit gates
- **Flexible slot assignment**: Larger vehicles can use bigger spots
- **Time-based pricing**: Hourly rates with charging fees