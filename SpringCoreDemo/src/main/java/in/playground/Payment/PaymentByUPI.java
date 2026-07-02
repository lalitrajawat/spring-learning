package in.playground.Payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("upi")
public class PaymentByUPI implements PaymentService{
    @Override
    public void Payment() {
        System.out.println("UPI Payment done!!");
    }
}
