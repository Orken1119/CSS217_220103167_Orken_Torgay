package week13.task03;

public interface ShippingRateStrategy {
    double calculate(double weightKg, int distanceKm);
    String serviceName();
}

class StandardGroundStrategy implements ShippingRateStrategy {
    @Override
    public double calculate(double weightKg, int distanceKm) {
        return 4.5 + weightKg * 1.1 + distanceKm * 0.02;
    }

    @Override
    public String serviceName() { return "Standard Ground"; }
}

class ExpressAirStrategy implements ShippingRateStrategy {
    @Override
    public double calculate(double weightKg, int distanceKm) {
        return 14.0 + weightKg * 2.8 + distanceKm * 0.05;
    }

    @Override
    public String serviceName() { return "Express Air"; }
}

class SameDayCourierStrategy implements ShippingRateStrategy {
    @Override
    public double calculate(double weightKg, int distanceKm) {
        if (distanceKm > 80) {
            return 35.0 + weightKg * 3.5 + (distanceKm-80) * 0.4;
        }
        return 22.0 + weightKg * 2.5;
    }

    @Override
    public String serviceName() { return "Same-Day Courier"; }
}

