package in.playground.service;


import in.playground.model.Order;
import in.playground.service.payment.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final RestaurantService restaurantService;
    private final PaymentService cashPayment;
    private final PaymentService upiPayment;
    private final KitchenService kitchenService;
    private final DeliveryService deliveryService;
    private final NotificationService notificationService;

    public OrderService(
            RestaurantService restaurantService,
            @Qualifier("cash") PaymentService cashPayment,
            @Qualifier("upi") PaymentService upiPayment,
            KitchenService kitchenService,
            DeliveryService deliveryService,
            NotificationService notificationService) {

        this.restaurantService = restaurantService;
        this.cashPayment = cashPayment;
        this.upiPayment = upiPayment;
        this.kitchenService = kitchenService;
        this.deliveryService = deliveryService;
        this.notificationService = notificationService;
    }

    public void placeOrder(Order order) throws InterruptedException {
        System.out.println("========== FOOD DELIVERY SYSTEM ==========");

        restaurantService.acceptOrder(order);
        System.out.println();
        Thread.sleep(1000);

        // Online Payment
        if (order.getPaymentMethod().equals("upi")) {
            upiPayment.processPayment(order);
            System.out.println();
            Thread.sleep(3000);
        }

        kitchenService.prepareFood(order);
        System.out.println();
        Thread.sleep(3000);

        deliveryService.assignDelivery(order);
        System.out.println();
        Thread.sleep(1000);

        // Cash On Delivery
        if (order.getPaymentMethod().equals("cash")) {
            cashPayment.processPayment(order);
            System.out.println();
            Thread.sleep(3000);
        }

        notificationService.sendNotification(order);
        System.out.println();
        Thread.sleep(1000);


        System.out.println("========================================\n" +
                "Order ID : "+order.getOrderId()+"\n" +
                "Customer : "+order.getCustomerName()+"\n" +
                "Food : "+order.getFoodName()+"\n" +
                "Total : ₹"+order.getPrice()+"\n" +
                "\n" +
                "Status : Delivered ✅\n" +
                "\n" +
                "Thank you for ordering!\n" +
                "========================================");
    }
}
