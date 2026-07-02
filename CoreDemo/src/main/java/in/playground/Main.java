package in.playground;

import in.playground.Notification.EmailServece;
import in.playground.Notification.NotificationServices;

public class Main {
    static void main() {
        OrderServece order = new OrderServece();
        NotificationServices notification = new EmailServece();
        order.setNoti(notification);
        order.placeOrder();
    }
}
