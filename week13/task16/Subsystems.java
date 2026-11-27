package week13.task16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class CreditBureauAdapter {
    int fetchScore(String applicantId) {
        return applicantId.equals("app-vip") ? 760 : 690;
    }
}

class DebtToIncomeCalculator {
    double compute(double debt, double income) {
        return income <= 0 ? 1.0 : debt / income;
    }
}

class FraudScreeningEngine {
    boolean hasFraudFlag(String applicantId) {
        return applicantId.contains("fraud");
    }
}

class ComplianceAuditLogger {
    private final List<String> log = new ArrayList<>();

    void record(String entry) {
        log.add(entry);
        System.out.println("  [Audit] " + entry);
    }

    List<String> entries() {
        return Collections.unmodifiableList(log);
    }
}

class DecisionReport {
    final String applicantId;
    final String decision;
    final String reason;

    DecisionReport(String applicantId, String decision, String reason) {
        this.applicantId = applicantId;
        this.decision = decision;
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "DecisionReport{id=" + applicantId + ", decision=" + decision + ", reason=" + reason + "}";
    }
}

