package week13.task16;

public class UnderwritingFacade {
    private final CreditBureauAdapter bureau = new CreditBureauAdapter();
    private final DebtToIncomeCalculator dtiCalc = new DebtToIncomeCalculator();
    private final FraudScreeningEngine fraud = new FraudScreeningEngine();
    private final ComplianceAuditLogger audit = new ComplianceAuditLogger();
    private RiskScoringStrategy strategy;

    public UnderwritingFacade(RiskScoringStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RiskScoringStrategy strategy) {
        this.strategy = strategy;
    }

    public DecisionReport assess(String applicantId, double debt, double income) {
        if (fraud.hasFraudFlag(applicantId)) {
            audit.record("SHORT_CIRCUIT fraud detected for " + applicantId);
            return new DecisionReport(applicantId, "REJECTED", "fraud_flag");
        }
        int score = bureau.fetchScore(applicantId);
        double dti = dtiCalc.compute(debt, income);
        String decision = strategy.evaluate(score, dti, income - debt);
        audit.record("Assessed " + applicantId + " score=" + score + " dti=" + String.format("%.2f", dti) + " -> " + decision);
        return new DecisionReport(applicantId, decision, "scored");
    }
}

