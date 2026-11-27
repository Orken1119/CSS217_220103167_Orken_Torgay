package week13.task20;

import java.util.Map;

public interface AllocationStrategy {
    Map<String, Double> targetWeights();
    String name();
}

class AggressiveEquityStrategy implements AllocationStrategy {
    @Override
    public Map<String, Double> targetWeights() {
        return Map.of("SPY", 0.70, "QQQ", 0.20, "BND", 0.10);
    }

    @Override
    public String name() { return "AggressiveEquity"; }
}

class BalancedIndexStrategy implements AllocationStrategy {
    @Override
    public Map<String, Double> targetWeights() {
        return Map.of("SPY", 0.50, "QQQ", 0.10, "BND", 0.40);
    }

    @Override
    public String name() { return "BalancedIndex"; }
}

class CapitalPreservationStrategy implements AllocationStrategy {
    @Override
    public Map<String, Double> targetWeights() {
        return Map.of("SPY", 0.20, "QQQ", 0.05, "BND", 0.75);
    }

    @Override
    public String name() { return "CapitalPreservation"; }
}

