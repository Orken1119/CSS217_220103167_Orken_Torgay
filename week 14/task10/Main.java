package week14.task10;

public class Main {
    public static void main(String[] args) {
        PaymentGateway stripe = new StripeSdkAdapter();
        String tx1 = stripe.charge("cus_01", 2499);
        System.out.println("Stripe refund ok=" + stripe.refund(tx1));

        PaymentGateway pp = new PayPalLegacyAdapter();
        String tx2 = pp.charge("orken@sdu.edu.kz", 1500);
        System.out.println("PayPal refund ok=" + pp.refund(tx2));
    }
}

