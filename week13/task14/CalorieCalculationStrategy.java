package week13.task14;

public interface CalorieCalculationStrategy {
    double estimate(double avgHr, int minutes, double weightKg);
    String type();
}

class CardioMetStrategy implements CalorieCalculationStrategy {
    @Override
    public double estimate(double avgHr, int minutes, double weightKg) {
        return (avgHr * 0.63 + weightKg * 0.19) * minutes / 10.0;
    }

    @Override
    public String type() { return "CardioMET"; }
}

class StrengthLoadStrategy implements CalorieCalculationStrategy {
    @Override
    public double estimate(double avgHr, int minutes, double weightKg) {
        return (avgHr * 0.45 + weightKg * 0.25) * minutes / 11.0;
    }

    @Override
    public String type() { return "StrengthLoad"; }
}

class HiitIntervalStrategy implements CalorieCalculationStrategy {
    @Override
    public double estimate(double avgHr, int minutes, double weightKg) {
        return (avgHr * 0.78 + weightKg * 0.22) * minutes / 9.0;
    }

    @Override
    public String type() { return "HIIT"; }
}

