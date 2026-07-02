package in.playground.service;

import in.playground.model.FoodItem;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class MenuService {

    private final Map<Integer, FoodItem> menu = new LinkedHashMap<>();

    public MenuService() {
        menu.put(1, new FoodItem("Veg Burger", 120.0));
        menu.put(2, new FoodItem("Cheese Burger", 180.0));
        menu.put(3, new FoodItem("Chicken Burger", 250.0));
        menu.put(4, new FoodItem("Margherita Pizza", 299.0));
        menu.put(5, new FoodItem("Farmhouse Pizza", 399.0));
        menu.put(6, new FoodItem("Chicken Pizza", 499.0));
        menu.put(7, new FoodItem("French Fries", 99.0));
        menu.put(8, new FoodItem("Pasta", 199.0));
        menu.put(9, new FoodItem("Sandwich", 149.0));
        menu.put(10, new FoodItem("Coke", 60.0));
    }

    public void displayMenu() {
        System.out.println("========== FOOD MENU ==========");

        menu.forEach((key, value) ->
                System.out.println(key + ". " +
                        value.getName() +
                        " - ₹" +
                        value.getPrice()));

        System.out.println("===============================");
    }

    public FoodItem getFoodItem(int choice) {
        return menu.get(choice);
    }
}