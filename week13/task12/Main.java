package week13.task12;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Double> cart = List.of(45.0, 30.0, 55.0);

        BillingFacade billing = new BillingFacade(new SeasonalPercentageDiscount());
        billing.finalizeCart("u101", cart);

        billing.setStrategy(new TieredLoyaltyDiscount());
        billing.finalizeCart("vip_orken", cart);

        billing.setStrategy(new BundleThresholdDiscount());
        billing.finalizeCart("u101", cart);
    }
}

