public class Lunch extends Menu {

    @Override
    public void loadMenu() {

        menuItems.add(new FoodItem("Veg Meals", 120, 0));
        menuItems.add(new FoodItem("Chicken Biryani", 180, 0));
        menuItems.add(new FoodItem("Mutton Biryani", 250, 0));
        menuItems.add(new FoodItem("Veg Fried Rice", 140, 0));
        menuItems.add(new FoodItem("Chicken Fried Rice", 170, 0));
        menuItems.add(new FoodItem("Curd Rice", 80, 0));
        menuItems.add(new FoodItem("Lemon Rice", 90, 0));
        menuItems.add(new FoodItem("Sambar Rice", 100, 0));
        menuItems.add(new FoodItem("Paneer Fried Rice", 160, 0));
        menuItems.add(new FoodItem("Fish Meals", 220, 0));
    }
}