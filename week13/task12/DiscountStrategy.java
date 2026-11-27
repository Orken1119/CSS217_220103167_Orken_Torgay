package week13.task12;

public interface DiscountStrategy {
    double apply(double total, int itemCount, String tier);
}

class SeasonalPercentageDiscount implements DiscountStrategy {
    @Override
    public double apply(double total, int itemCount, String tier) {
        return total * 0.85;
    }
}

class TieredLoyaltyDiscount implements DiscountStrategy {
    @Override
    public double apply(double total, int itemCount, String tier) {
        if (tier.equals("GOLD")) return total * 0.80;
        if (tier.equals("SILVER")) return total * 0.90;
        return total * 0.95;
    }
}

class BundleThresholdDiscount implements DiscountStrategy {
    @Override
    public double apply(double total, int itemCount, String tier) {
        return itemCount >= 3 ? Math.max(0, total - 25.0) : total;
    }
}

