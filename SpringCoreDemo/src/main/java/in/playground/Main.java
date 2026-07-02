package in.playground;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AddConfig.class);
        OrderService service = context.getBean(OrderService.class);

        service.placeOrder();
    }
}
