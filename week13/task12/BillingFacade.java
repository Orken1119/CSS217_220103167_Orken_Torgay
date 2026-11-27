package week13.task12;

import java.util.List;

public class BillingFacade {
    private final CartAnalyzer analyzer = new CartAnalyzer();
    private final MemberProfileService profiles = new MemberProfileService();
    private final CouponValidator validator = new CouponValidator();
    private final PointsLedger ledger = new PointsLedger();
    private DiscountStrategy strategy;

    public BillingFacade(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public double finalizeCart(String userId, List<Double> cart) {
        double raw = analyzer.sum(cart);
        if (!validator.isEligible(userId, raw)) throw new IllegalArgumentException("ineligible cart");
        String tier = profiles.getTier(userId);
        double finalPrice = Math.round(strategy.apply(raw, cart.size(), tier) * 100.0) / 100.0;
        System.out.println("  [Billing] user=" + userId + " raw=$" + raw + " -> final=$" + finalPrice);
        ledger.creditPoints(userId, finalPrice);
        return finalPrice;
    }
}

