package in.playground.service.payment;

import in.playground.model.Order;
import org.springframework.stereotype.Component;

public interface PaymentService {
     void processPayment(Order order);
}