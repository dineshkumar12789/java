public class Snacks extends Menu {

    @Override
    public void loadMenu() {

        menuItems.add(new FoodItem("Samosa", 20, 0));
        menuItems.add(new FoodItem("Veg Puff", 25, 0));
        menuItems.add(new FoodItem("French Fries", 90, 0));
        menuItems.add(new FoodItem("Burger", 120, 0));
        menuItems.add(new FoodItem("Pizza", 250, 0));
        menuItems.add(new FoodItem("Sandwich", 80, 0));
        menuItems.add(new FoodItem("Ice Cream", 60, 0));
        menuItems.add(new FoodItem("Fresh Juice", 50, 0));
        menuItems.add(new FoodItem("Tea", 15, 0));
        menuItems.add(new FoodItem("Coffee", 20, 0));
    }
}