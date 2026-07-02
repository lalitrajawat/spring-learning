package in.playground.service;

import in.playground.model.Order;
import org.springframework.stereotype.Component;

@Component
public class RestaurantService {
    public void acceptOrder(Order order){
        System.out.println("Restaurant accepted your order.");
        System.out.println("Customer: "+order.getCustomerName());
        System.out.println("Food: "+order.getFoodName());
        System.out.println("Quantity: "+order.getQuantity());
    }
}