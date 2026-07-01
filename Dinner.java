public class Dinner extends Menu {

    @Override
    public void loadMenu() {

        menuItems.add(new FoodItem("Parotta", 25, 0));
        menuItems.add(new FoodItem("Chapathi", 30, 0));
        menuItems.add(new FoodItem("Butter Naan", 50, 0));
        menuItems.add(new FoodItem("Plain Naan", 40, 0));
        menuItems.add(new FoodItem("Chicken Curry", 180, 0));
        menuItems.add(new FoodItem("Paneer Butter Masala", 160, 0));
        menuItems.add(new FoodItem("Egg Curry", 90, 0));
        menuItems.add(new FoodItem("Veg Noodles", 130, 0));
        menuItems.add(new FoodItem("Chicken Noodles", 170, 0));
        menuItems.add(new FoodItem("Tomato Soup", 70, 0));
    }
}