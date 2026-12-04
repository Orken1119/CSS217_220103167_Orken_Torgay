package week14.task04;

public class Main {
    public static void main(String[] args) {
        String severity = "CRITICAL";
        Notifier n = new InAppNotifier("oncall");
        if (severity.equals("HIGH") || severity.equals("CRITICAL")) {
            n = new EmailNotifierDecorator(new SlackWebhookDecorator(n));
        }
        if (severity.equals("CRITICAL")) {
            n = new SmsNotifierDecorator(n);
        }
        n.send("DB primary latency > 2000ms");
    }
}

