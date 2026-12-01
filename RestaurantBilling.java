import java.util.Scanner;


abstract class FoodItem {

    private final String name;
    private final double price;

  
    FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

   
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

  
    abstract void displayDetails();
}

// Child Class
class VegItem extends FoodItem {

    VegItem(String name, double price) {
        super(name, price);
    }

    @Override
    void displayDetails() {
        System.out.println(getName() + " - Rs." + getPrice() + " (Veg)");
    }
}

// Child Class
class NonVegItem extends FoodItem {

    NonVegItem(String name, double price) {
        super(name, price);
    }

    @Override
    void displayDetails() {
        System.out.println(getName() + " - Rs." + getPrice() + " (Non-Veg)");
    }
}

// Main Class
public class RestaurantBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating Objects
        FoodItem[] menu = {
            new VegItem("Paneer Pizza", 150),
            new VegItem("Veg Burger", 80),
            new NonVegItem("Chicken Burger", 120),
            new NonVegItem("Chicken Pizza", 200)
        };

        double total = 0;

        System.out.println("================================");
        System.out.println("    RESTAURANT BILLING SYSTEM");
        System.out.println("================================");

        // Display Menu
        System.out.println("\n----------- MENU ---------------");

        for (int i = 0; i < menu.length; i++) {
            System.out.print((i + 1) + ". ");
            menu[i].displayDetails();
        }

        System.out.println("--------------------------------");

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        // Taking Orders
        for (int i = 1; i <= n; i++) {

            System.out.print("\nEnter item number: ");
            int choice = sc.nextInt();

            if (choice < 1 || choice > menu.length) {
                System.out.println("Invalid choice! Try again.");
                i--;
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Invalid quantity! Try again.");
                i--;
                continue;
            }

            FoodItem selectedItem = menu[choice - 1];

            double amount = selectedItem.getPrice() * quantity;

            total = total + amount;

            System.out.println("Item: " + selectedItem.getName());
            System.out.println("Quantity: " + quantity);
            System.out.println("Amount: Rs." + amount);
        }

        // Bill Calculation
        double gst = total * 0.05;
        double finalAmount = total + gst;

        // Display Final Bill
        System.out.println("\n================================");
        System.out.println("           FINAL BILL");
        System.out.println("================================");

        System.out.println("Total Amount: Rs." + total);
        System.out.println("GST (5%): Rs." + gst);

        System.out.println("--------------------------------");
        System.out.println("Final Amount: Rs." + finalAmount);

        System.out.println("================================");
        System.out.println("      THANK YOU! VISIT AGAIN");
        System.out.println("================================");

        sc.close();
    }
}
