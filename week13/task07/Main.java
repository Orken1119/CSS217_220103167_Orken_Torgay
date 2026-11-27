package week13.task07;

public class Main {
    public static void main(String[] args) {
        NotificationFacade notify = new NotificationFacade(new EmailDelivery());
        notify.sendAlert("orken", "login_alert", "New sign-in from Linux");

        notify.setStrategy(new SmsDelivery());
        notify.sendAlert("orken", "otp_code", "Your code is 482910");

        notify.setStrategy(new PushNotificationDelivery());
        notify.sendAlert("orken", "grade_posted", "CSS217 Lab 13 updated");
    }
}

