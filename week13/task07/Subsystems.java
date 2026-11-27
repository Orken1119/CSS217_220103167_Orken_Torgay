package week13.task07;

class UserPreferenceStore {
    String resolveContact(String userId, String channel) {
        if (channel.equals("EMAIL")) return userId + "@sdu.edu.kz";
        if (channel.equals("SMS")) return "+7701000" + Math.abs(userId.hashCode() % 9000 + 1000);
        return "device_token_" + userId;
    }
}

class TemplateFormatter {
    String render(String key, String payload) {
        return "[" + key.toUpperCase() + "] " + payload;
    }
}

class DeliveryLogger {
    void log(String userId, String channel, boolean ok) {
        System.out.println("  [Log] user=" + userId + " channel=" + channel + " status=" + (ok ? "SENT" : "FAILED"));
    }
}

