
class Notification {

    void sendNotification() {
        System.out.println("Sending a notification...");
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Email Notification: Your order has been confirmed.");
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("SMS Notification: Your OTP is 123456.");
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Push Notification: You have received a new message.");
    }
}

public class NotificationManagement {

    public static void main(String[] args) {

        Notification notification;

        notification = new EmailNotification();
        notification.sendNotification();

        notification = new SMSNotification();
        notification.sendNotification();

        notification = new PushNotification();
        notification.sendNotification();
    }
}
