package in.playground.service.payment;

import in.playground.model.Order;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cash")
public class CashPayment implements PaymentService{
    @Override
    public void processPayment(Order order){
        System.out.println("========== Payment ==========");
        System.out.println("Processing Payment...");
        System.out.println("Customer : "+order.getCustomerName());
        System.out.println("Amount   : ₹"+order.getPrice());
        System.out.println("Payment Cash On Delivery ✅");
        System.out.println("=============================");
    }
}
