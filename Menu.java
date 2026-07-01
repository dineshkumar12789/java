import java.util.ArrayList;

public abstract class Menu {

    protected ArrayList<FoodItem> menuItems;

    public Menu() {
        menuItems = new ArrayList<>();
        loadMenu();
    }

    // Every child class must load its own menu
    public abstract void loadMenu();

    // Display Menu
    public void displayMenu() {

        System.out.println("----------------------------------------");
        System.out.printf("%-5s %-20s %-10s%n",
                "No", "Item", "Price");
        System.out.println("----------------------------------------");

        for (int i = 0; i < menuItems.size(); i++) {

            FoodItem item = menuItems.get(i);

            System.out.printf("%-5d %-20s Rs.%.2f%n",
                    i + 1,
                    item.getItemName(),
                    item.getPrice());
        }

        System.out.println("----------------------------------------");
    }

    // Return selected item
    public FoodItem getItem(int choice) {

        if (choice >= 1 && choice <= menuItems.size()) {

            FoodItem item = menuItems.get(choice - 1);

            return new FoodItem(
                    item.getItemName(),
                    item.getPrice(),
                    0
            );
        }

        return null;
    }
}
