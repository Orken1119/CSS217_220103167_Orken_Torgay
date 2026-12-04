package week14.task04;

public interface Notifier {
    void send(String alertMessage);
}

class InAppNotifier implements Notifier {
    private final String user;
    InAppNotifier(String user) { this.user = user; }

    @Override
    public void send(String alertMessage) {
        System.out.println("  [InApp -> " + user + "] " + alertMessage);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected final Notifier next;
    NotifierDecorator(Notifier next) { this.next = next; }

    @Override
    public void send(String alertMessage) {
        next.send(alertMessage);
    }
}

class EmailNotifierDecorator extends NotifierDecorator {
    EmailNotifierDecorator(Notifier next) { super(next); }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("  [Email] " + alertMessage);
    }
}

class SmsNotifierDecorator extends NotifierDecorator {
    SmsNotifierDecorator(Notifier next) { super(next); }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("  [SMS] " + alertMessage);
    }
}

class SlackWebhookDecorator extends NotifierDecorator {
    SlackWebhookDecorator(Notifier next) { super(next); }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("  [Slack #ops] " + alertMessage);
    }
}

