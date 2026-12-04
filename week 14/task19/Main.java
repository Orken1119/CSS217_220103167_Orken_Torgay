package week14.task19;

public class Main {
    public static void main(String[] args) {
        SmsGateway sms = new RateLimitProxy(new CarrierSmsGateway(), "svc-auth", 2, 5000);
        sms.sendMessage("+77011112233", "Code: 1122");
        sms.sendMessage("+77011112233", "Code: 3344");
        try {
            sms.sendMessage("+77011112233", "Code: 5566");
        } catch (IllegalStateException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}

