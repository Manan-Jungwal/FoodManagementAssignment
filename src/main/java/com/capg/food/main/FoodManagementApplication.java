package com.capg.food.main;

import com.capg.food.entity.Category;
import com.capg.food.entity.FoodItem;
import com.capg.food.service.CategoryService;
import com.capg.food.service.FoodService;
import com.capg.food.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.*;

public class FoodManagementApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("Spring.xml");

        CategoryService categoryService =
                context.getBean(CategoryService.class);

        FoodService foodService =
                context.getBean(FoodService.class);

        OrderService orderService =
                context.getBean(OrderService.class);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== FOOD MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Category");
            System.out.println("2. View Categories");
            System.out.println("3. Add Food Item");
            System.out.println("4. View Items By Category");
            System.out.println("5. Place Order");
            System.out.println("6. Calculate Order Total");
            System.out.println("7. Delete Food Item");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Category Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    categoryService.addCategory(cname, desc);
                    break;

                case 2:
                    List<Category> categories =
                            categoryService.viewAllCategories();

                    for (Category c : categories) {
                        System.out.println(
                                c.getId() + " - " +
                                c.getCategoryName() + " - " +
                                c.getDescription()
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Category ID: ");
                    Long catId = sc.nextLong();

                    sc.nextLine();
                    System.out.print("Enter Item Name: ");
                    String itemName = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    foodService.addFoodItem(catId, itemName, price);
                    break;

                case 4:
                    System.out.print("Enter Category ID: ");
                    Long cid = sc.nextLong();

                    List<FoodItem> items =
                            foodService.getItemsByCategory(cid);

                    for (FoodItem item : items) {
                        System.out.println(
                                item.getId() + " - " +
                                item.getItemName() + " - " +
                                item.getPrice()
                        );
                    }
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter number of items: ");
                    int count = sc.nextInt();

                    List<Long> itemIds = new ArrayList<>();

                    for (int i = 0; i < count; i++) {
                        System.out.print("Enter Food Item ID: ");
                        itemIds.add(sc.nextLong());
                    }

                    orderService.placeOrder(itemIds, customerName);
                    break;

                case 6:
                    System.out.print("Enter Order ID: ");
                    Long orderId = sc.nextLong();

                    double total =
                            orderService.calculateTotal(orderId);

                    System.out.println("Total Bill = " + total);
                    break;

                case 7:
                    System.out.print("Enter Food Item ID: ");
                    Long itemId = sc.nextLong();

                    foodService.removeFoodItem(itemId);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    ((ClassPathXmlApplicationContext) context).close();
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}