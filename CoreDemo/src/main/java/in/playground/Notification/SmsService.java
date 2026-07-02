package in.playground.Notification;

public class SmsService implements NotificationServices{
    @Override
    public void sendNotification() {
        System.out.println("Email notification sent on SMS!!");

    }
}
