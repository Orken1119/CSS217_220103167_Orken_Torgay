package week13.task07;

public interface DeliveryChannelStrategy {
    boolean send(String contact, String message);
    String channel();
}

class EmailDelivery implements DeliveryChannelStrategy {
    @Override
    public boolean send(String contact, String message) {
        System.out.println("  [Email] -> " + contact + ": " + message);
        return true;
    }

    @Override
    public String channel() { return "EMAIL"; }
}

class SmsDelivery implements DeliveryChannelStrategy {
    @Override
    public boolean send(String contact, String message) {
        System.out.println("  [SMS] -> " + contact + ": " + message);
        return true;
    }

    @Override
    public String channel() { return "SMS"; }
}

class PushNotificationDelivery implements DeliveryChannelStrategy {
    @Override
    public boolean send(String contact, String message) {
        System.out.println("  [Push] -> " + contact + ": " + message);
        return true;
    }

    @Override
    public String channel() { return "PUSH"; }
}

