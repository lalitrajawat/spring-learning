package in.playground.service;

import in.playground.model.Order;
import org.springframework.stereotype.Component;

@Component
public class DeliveryService {
    public void assignDelivery(Order order){
        System.out.println("========== Delivery ==========\n" +
                "Delivery Partner Assigned\n" +
                "Deliver To : "+order.getAddress()+"\n" +
                "Estimated Time : 25 minutes\n" +
                "==============================");
    }
}
