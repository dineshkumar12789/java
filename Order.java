import java.util.ArrayList;
import java.util.Scanner;

public class Order {

    private ArrayList<FoodItem> orderList;
    private Scanner sc;

    private Breakfast breakfast;
    private Lunch lunch;
    private Dinner dinner;
    private Snacks snacks;

    public Order() {

        orderList = new ArrayList<>();

        sc = new Scanner(System.in);

        breakfast = new Breakfast();
        lunch = new Lunch();
        dinner = new Dinner();
        snacks = new Snacks();
    }

    // Add Food Items
    public void addOrder() {

        int category;
        char choice = 0;

        do {

            System.out.println("\n========== FOOD CATEGORIES ==========");
            System.out.println("1. Breakfast");
            System.out.println("2. Lunch");
            System.out.println("3. Dinner");
            System.out.println("4. Snacks");
            System.out.print("Choose Category : ");

            category = sc.nextInt();

            Menu selectedMenu = null;

            switch(category) {

                case 1:
                    selectedMenu = breakfast;
                    break;

                case 2:
                    selectedMenu = lunch;
                    break;

                case 3:
                    selectedMenu = dinner;
                    break;

                case 4:
                    selectedMenu = snacks;
                    break;

                default:
                    System.out.println("Invalid Category");
                    continue;
            }

            selectedMenu.displayMenu();

            System.out.print("\nEnter Item Number : ");
            int itemNo = sc.nextInt();

            FoodItem item = selectedMenu.getItem(itemNo);

            if(item == null) {

                System.out.println("Invalid Item.");
                continue;
            }

            System.out.print("Enter Quantity : ");
            int qty = sc.nextInt();

            item.setQuantity(qty);

            orderList.add(item);

            System.out.println(item.getItemName() + " Added Successfully.");

            System.out.print("\nAdd More Items (Y/N) : ");
            choice = sc.next().charAt(0);

        } while(choice=='Y' || choice=='y');

    }

    // View Order
    public void viewOrder() {

        if(orderList.isEmpty()) {

            System.out.println("\nNo Items Ordered.");
            return;
        }

        System.out.println("\n==============================================================");
        System.out.printf("%-5s %-20s %-10s %-10s %-10s\n",
                "No","Item","Price","Qty","Total");
        System.out.println("==============================================================");

        int count=1;

        for(FoodItem item : orderList) {

            System.out.printf("%-5d %-20s %-10.2f %-10d %-10.2f\n",
                    count++,
                    item.getItemName(),
                    item.getPrice(),
                    item.getQuantity(),
                    item.getTotal());
        }

        System.out.println("==============================================================");
    }

    // Update Quantity
    public void updateQuantity() {

        if(orderList.isEmpty()) {

            System.out.println("Order List Empty.");
            return;
        }

        viewOrder();

        System.out.print("\nEnter Item Number : ");
        int itemNo = sc.nextInt();

        if(itemNo<1 || itemNo>orderList.size()) {

            System.out.println("Invalid Item.");
            return;
        }

        System.out.print("Enter New Quantity : ");
        int qty = sc.nextInt();

        orderList.get(itemNo-1).setQuantity(qty);

        System.out.println("Quantity Updated.");
    }

    // Remove Item
    public void removeItem() {

        if(orderList.isEmpty()) {

            System.out.println("Order List Empty.");
            return;
        }

        viewOrder();

        System.out.print("\nEnter Item Number to Remove : ");
        int itemNo = sc.nextInt();

        if(itemNo<1 || itemNo>orderList.size()) {

            System.out.println("Invalid Item.");
            return;
        }

        orderList.remove(itemNo-1);

        System.out.println("Item Removed Successfully.");
    }

    // Calculate Sub Total
    public double getSubTotal() {

        double total = 0;

        for(FoodItem item : orderList) {

            total += item.getTotal();
        }

        return total;
    }

    // Return Order List
    public ArrayList<FoodItem> getOrderList() {

        return orderList;
    }

}