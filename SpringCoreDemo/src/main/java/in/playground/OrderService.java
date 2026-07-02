package in.playground;
import in.playground.Payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class OrderService {

    private final PaymentService paymentService;

    @Autowired
    public OrderService(@Qualifier("cash") PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.Payment();
        System.out.println("Order Placed!!");
    }

}
