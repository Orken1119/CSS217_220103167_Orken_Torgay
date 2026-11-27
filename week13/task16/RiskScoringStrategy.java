package week13.task16;

public interface RiskScoringStrategy {
    String evaluate(int creditScore, double dti, double cashFlow);
}

class ConservativeCreditStrategy implements RiskScoringStrategy {
    @Override
    public String evaluate(int creditScore, double dti, double cashFlow) {
        if (creditScore >= 740 && dti <= 0.30) return "APPROVED";
        if (creditScore >= 680 && dti <= 0.38) return "REVIEW";
        return "REJECTED";
    }
}

class StandardRetailStrategy implements RiskScoringStrategy {
    @Override
    public String evaluate(int creditScore, double dti, double cashFlow) {
        if (creditScore >= 670 && dti <= 0.42) return "APPROVED";
        if (creditScore >= 620) return "REVIEW";
        return "REJECTED";
    }
}

class CashFlowGrowthStrategy implements RiskScoringStrategy {
    @Override
    public String evaluate(int creditScore, double dti, double cashFlow) {
        if (cashFlow >= 5000 && dti <= 0.48) return "APPROVED";
        if (creditScore >= 650) return "REVIEW";
        return "REJECTED";
    }
}

