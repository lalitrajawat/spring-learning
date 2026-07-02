package in.playground.Notification;

public class EmailServece implements NotificationServices{

    @Override
    public void sendNotification() {
        System.out.println("Email notification sent on Email!!");

    }

}
