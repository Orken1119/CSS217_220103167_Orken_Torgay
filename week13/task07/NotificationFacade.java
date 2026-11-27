package week13.task07;

public class NotificationFacade {
    private final UserPreferenceStore prefs = new UserPreferenceStore();
    private final TemplateFormatter formatter = new TemplateFormatter();
    private final DeliveryLogger logger = new DeliveryLogger();
    private DeliveryChannelStrategy strategy;

    public NotificationFacade(DeliveryChannelStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DeliveryChannelStrategy strategy) {
        this.strategy = strategy;
    }

    public void sendAlert(String userId, String messageKey, String payload) {
        if (userId == null || userId.isBlank()) throw new IllegalArgumentException("userId empty");
        String contact = prefs.resolveContact(userId, strategy.channel());
        String msg = formatter.render(messageKey, payload);
        boolean ok = strategy.send(contact, msg);
        logger.log(userId, strategy.channel(), ok);
    }
}

