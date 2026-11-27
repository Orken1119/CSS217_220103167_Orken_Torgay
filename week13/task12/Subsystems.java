package week13.task12;

import java.util.List;

class CartAnalyzer {
    double sum(List<Double> prices) {
        double s = 0;
        for (double p : prices) s += p;
        return s;
    }
}

class MemberProfileService {
    String getTier(String userId) {
        return userId.startsWith("vip") ? "GOLD" : "SILVER";
    }
}

class CouponValidator {
    boolean isEligible(String userId, double total) {
        return total > 0 && userId != null && !userId.isBlank();
    }
}

class PointsLedger {
    void creditPoints(String userId, double finalAmount) {
        int pts = (int)(finalAmount / 10);
        System.out.println("  [Ledger] +" + pts + " pts for " + userId);
    }
}

