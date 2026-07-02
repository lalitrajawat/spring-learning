package in.playground;

import in.playground.config.AppConfig;
import in.playground.model.FoodItem;
import in.playground.model.Order;
import in.playground.service.MenuService;
import in.playground.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderService = context.getBean(OrderService.class);
        MenuService menuService = context.getBean(MenuService.class);

        Scanner sc = new Scanner(System.in);

        System.out.println("========= Welcome to Food Delivery =========\n");

        System.out.print("Enter Customer Name : ");
        String customerName = sc.nextLine();

        menuService.displayMenu();

        System.out.print("\nChoose Food (1-10): ");
        int choice = sc.nextInt();

        FoodItem item = menuService.getFoodItem(choice);

        if (item == null) {
            System.out.println("❌ Invalid Choice!");
            return;
        }

        System.out.print("Enter Quantity : ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Delivery Address : ");
        String address = sc.nextLine();


        System.out.println("....Payment....\n1. Online Payment\n2. Cash On Delivery");
        System.out.println("Select payment method : ");
        int payment = sc.nextInt();
        String paymentMethod = "";
        if (payment == 1){
            paymentMethod = "upi";
        } else if (payment == 2){
            paymentMethod = "cash";
        } else System.out.println("Wrong input!!");


        Order order = new Order(
                101,
                customerName,
                item.getName(),
                quantity,
                item.getPrice() * quantity,
                address,
                paymentMethod
        );

        orderService.placeOrder(order);

        sc.close();
    }
}