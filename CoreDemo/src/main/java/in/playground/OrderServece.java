package in.playground;

import in.playground.Notification.EmailServece;
import in.playground.Notification.NotificationServices;

public class OrderServece {
    NotificationServices noti;
    public OrderServece(NotificationServices noti){
        this.noti = noti;
    }
    public OrderServece(){}

    public void placeOrder(){
        System.out.println("Order Placed!!");
        noti.sendNotification();
    }

    public void setNoti(NotificationServices noti) {
        this.noti = noti;
    }
}
