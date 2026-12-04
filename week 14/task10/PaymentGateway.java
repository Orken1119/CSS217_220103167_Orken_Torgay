package week14.task10;

public interface PaymentGateway {
    String charge(String accountId, long amountCents);
    boolean refund(String transactionId);
}

class StripeSdk {
    String createCharge(String customer, double dollars) {
        System.out.printf("  [Stripe] charging %s $%.2f%n", customer, dollars);
        return "ch_stripe_101";
    }

    int revertCharge(String chId) {
        System.out.println("  [Stripe] refunding " + chId);
        return 200;
    }
}

class PayPalLegacyApi {
    String submitPayment(String email, String amountStr) {
        System.out.println("  [PayPal] payment from " + email + " for $" + amountStr);
        return "PP-TX-998";
    }

    String cancelTx(String tx) {
        System.out.println("  [PayPal] voiding " + tx);
        return "OK";
    }
}

class StripeSdkAdapter implements PaymentGateway {
    private final StripeSdk sdk = new StripeSdk();

    @Override
    public String charge(String accountId, long amountCents) {
        if (amountCents <= 0) throw new IllegalArgumentException("amount must be positive");
        return sdk.createCharge(accountId, amountCents / 100.0);
    }

    @Override
    public boolean refund(String transactionId) {
        return sdk.revertCharge(transactionId) == 200;
    }
}

class PayPalLegacyAdapter implements PaymentGateway {
    private final PayPalLegacyApi api = new PayPalLegacyApi();

    @Override
    public String charge(String accountId, long amountCents) {
        if (amountCents <= 0) throw new IllegalArgumentException("amount must be positive");
        String amt = String.format("%.2f", amountCents / 100.0);
        return api.submitPayment(accountId, amt);
    }

    @Override
    public boolean refund(String transactionId) {
        return "OK".equals(api.cancelTx(transactionId));
    }
}

