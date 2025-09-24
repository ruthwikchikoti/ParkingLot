package strategies;

import enums.SpotType;

public class StandardPricingStrategy implements PricingStrategy {
    private static final double BIKE_RATE = 10.0;
    private static final double COMPACT_RATE = 20.0;
    private static final double REGULAR_RATE = 30.0;
    private static final double LARGE_RATE = 40.0;
    private static final double CHARGING_RATE = 15.0;
    
    @Override
    public double calculatePrice(SpotType spotType, long durationInMinutes, boolean usedCharging) {
        double baseRate = getBaseRate(spotType);
        double hours = Math.ceil(durationInMinutes / 60.0);
        double totalPrice = baseRate * hours;
        
        if (usedCharging) {
            totalPrice += CHARGING_RATE * hours;
        }
        
        return totalPrice;
    }
    
    private double getBaseRate(SpotType spotType) {
        switch (spotType) {
            case BIKE:
                return BIKE_RATE;
            case COMPACT:
                return COMPACT_RATE;
            case REGULAR:
                return REGULAR_RATE;
            case LARGE:
                return LARGE_RATE;
            default:
                return REGULAR_RATE;
        }
    }
}