package week13.task08;

public class Main {
    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade(new CreditCardPayment("4242", true));
        System.out.println("Attempt 1:");
        checkout.checkout("Monitor", 1, 320.0);

        System.out.println("\nAttempt 2 (switched to DigitalWallet):");
        checkout.setStrategy(new DigitalWalletPayment("apple-pay-91"));
        checkout.checkout("Monitor", 1, 320.0);

        System.out.println("\nAttempt 3 (BankTransfer):");
        checkout.setStrategy(new BankTransferPayment("KZ86125KZT5004"));
        checkout.checkout("Desk", 2, 150.0);
    }
}

