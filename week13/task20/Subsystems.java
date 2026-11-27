package week13.task20;

import java.util.List;
import java.util.Map;

class MarketPriceFeed {
    Map<String, Double> currentMix(String accountId) {
        return Map.of("SPY", 0.60, "QQQ", 0.25, "BND", 0.15);
    }
}

class DriftAnalyzer {
    double diff(double cur, double target) { return target - cur; }
}

class TaxLotEvaluator {
    List<String> harvestCandidates() { return List.of("QQQ-lot-2025-loss"); }
}

class OrderExecutionBroker {
    void submit(String ticker, double delta) {
        if (Math.abs(delta) < 0.01) return;
        String side = delta > 0 ? "BUY" : "SELL";
        System.out.println("  [Broker] " + side + " " + ticker + " (" + String.format("%.0f%%", Math.abs(delta) * 100) + ")");
    }
}

