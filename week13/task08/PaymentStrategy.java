package week13.task08;

public interface PaymentStrategy {
    boolean authorize(double amount);
    String method();
}

class CreditCardPayment implements PaymentStrategy {
    private final String last4;
    private final boolean shouldFail;

    CreditCardPayment(String last4, boolean shouldFail) {
        this.last4 = last4;
        this.shouldFail = shouldFail;
    }

    @Override
    public boolean authorize(double amount) {
        System.out.println("  [Card] 3DS check for ****" + last4 + " ($" + amount + ")");
        return !shouldFail && amount <= 5000;
    }

    @Override
    public String method() { return "CreditCard"; }
}

class DigitalWalletPayment implements PaymentStrategy {
    private final String walletId;

    DigitalWalletPayment(String walletId) { this.walletId = walletId; }

    @Override
    public boolean authorize(double amount) {
        System.out.println("  [Wallet] token auth for " + walletId + " ($" + amount + ")");
        return true;
    }

    @Override
    public String method() { return "DigitalWallet"; }
}

class BankTransferPayment implements PaymentStrategy {
    private final String iban;

    BankTransferPayment(String iban) { this.iban = iban; }

    @Override
    public boolean authorize(double amount) {
        System.out.println("  [Bank] IBAN debit verification " + iban + " ($" + amount + ")");
        return amount >= 10;
    }

    @Override
    public String method() { return "BankTransfer"; }
}

