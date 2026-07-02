package in.playground.Payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cash")
public class PaymentByCash implements PaymentService{
    @Override
    public void Payment() {
        System.out.println("Cash Payment Done!!!");
    }
}
