package week13.task20;

import java.util.List;
import java.util.Map;

public class PortfolioFacade {
    private final MarketPriceFeed feed = new MarketPriceFeed();
    private final DriftAnalyzer drift = new DriftAnalyzer();
    private final TaxLotEvaluator taxLots = new TaxLotEvaluator();
    private final OrderExecutionBroker broker = new OrderExecutionBroker();
    private AllocationStrategy strategy;

    public PortfolioFacade(AllocationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(AllocationStrategy strategy) {
        this.strategy = strategy;
    }

    public void rebalanceAccount(String accountId) {
        Map<String, Double> cur = feed.currentMix(accountId);
        Map<String, Double> target = strategy.targetWeights();
        List<String> harvest = taxLots.harvestCandidates();
        System.out.println("Rebalancing " + accountId + " [" + strategy.name() + "], tax-loss lots=" + harvest);
        for (String ticker : target.keySet()) {
            double delta = drift.diff(cur.getOrDefault(ticker, 0.0), target.get(ticker));
            broker.submit(ticker, delta);
        }
    }
}

