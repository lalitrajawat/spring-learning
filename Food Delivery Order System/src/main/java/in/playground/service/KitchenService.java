package in.playground.service;

import in.playground.model.Order;
import org.springframework.stereotype.Component;

@Component
public class KitchenService {
    public void prepareFood(Order order){
        System.out.println("========== Kitchen ==========\n" +
                "Preparing : "+order.getFoodName()+"\n" +
                "Quantity  : 2\n" +
                "Chef is cooking...\n" +
                "Food Ready \uD83C\uDF54\n" +
                "=============================");
    }
}
