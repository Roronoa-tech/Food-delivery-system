import java.util.Scanner;

class FoodItem {
    String itemName;
    double price;

    FoodItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }
}

class Restaurant {
    String name;
    FoodItem[] menu;

    Restaurant(String name, FoodItem[] menu) {
        this.name = name;
        this.menu = menu;
    }

    void displayMenu() {
        System.out.println("\n--- " + name + " Menu ---");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i].itemName + " - ₹" + menu[i].price);
        }
    }
}

class Order {
    FoodItem[] items = new FoodItem[10];
    int[] quantities = new int[10];
    int count = 0;

    double subtotal = 0;
    double deliveryCharge = 0;
    double tax = 0;
    double total = 0;

    void addItem(FoodItem item, int quantity) {
        items[count] = item;
        quantities[count] = quantity;
        count++;
    }

    void calculateTotal() {
        subtotal = 0;

        for (int i = 0; i < count; i++) {
            subtotal += items[i].price * quantities[i];
        }

        // Delivery logic
        if (subtotal > 500) {
            deliveryCharge = 0;
        } else {
            deliveryCharge = 50;
        }

        // Tax 5%
        tax = subtotal * 0.05;

        total = subtotal + deliveryCharge + tax;
    }

    void displayOrder() {
        System.out.println("\n====== ORDER SUMMARY ======");

        for (int i = 0; i < count; i++) {
            double itemTotal = items[i].price * quantities[i];
            System.out.println(items[i].itemName + " x" + quantities[i] + " = ₹" + itemTotal);
        }

        System.out.println("---------------------------");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Delivery Charge: ₹" + deliveryCharge);
        System.out.println("Tax (5%): ₹" + tax);
        System.out.println("TOTAL: ₹" + total);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create food items
        FoodItem f1 = new FoodItem("Burger", 100);
        FoodItem f2 = new FoodItem("Pizza", 300);
        FoodItem f3 = new FoodItem("Fries", 80);
        FoodItem f4 = new FoodItem("Coke", 50);

        FoodItem[] menu = {f1, f2, f3, f4};

        // Create restaurant
        Restaurant restaurant = new Restaurant("Food Hub", menu);

        // Create order
        Order order = new Order();

        restaurant.displayMenu();

        while (true) {
            System.out.print("\nEnter item number (0 to finish): ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            if (choice < 1 || choice > menu.length) {
                System.out.println("Invalid choice!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            order.addItem(menu[choice - 1], qty);
        }

        order.calculateTotal();
        order.displayOrder();

        sc.close();
    }
}