package in.playground.service;

import in.playground.model.Order;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {
    public void sendNotification(Order order){
        System.out.println("========== Notification ==========\n" +
                "Hello "+order.getCustomerName()+".\n" +
                "Your order has been confirmed.\n" +
                "Food : "+order.getFoodName()+"\n" +
                "Delivery Address : "+order.getAddress()+"\n" +
                "Thank you for ordering with us!\n" +
                "==============================");
    }
}
