package strategies;

import enums.SpotType;

public interface PricingStrategy {
    double calculatePrice(SpotType spotType, long durationInMinutes, boolean usedCharging);
}