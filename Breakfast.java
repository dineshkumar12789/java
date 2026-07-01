public class Breakfast extends Menu {

    @Override
    public void loadMenu() {

        menuItems.add(new FoodItem("Idli", 40, 0));
        menuItems.add(new FoodItem("Dosa", 60, 0));
        menuItems.add(new FoodItem("Poori", 50, 0));
        menuItems.add(new FoodItem("Pongal", 70, 0));
        menuItems.add(new FoodItem("Vada", 30, 0));
        menuItems.add(new FoodItem("Upma", 45, 0));
        menuItems.add(new FoodItem("Chapathi", 50, 0));
        menuItems.add(new FoodItem("Appam", 65, 0));
        menuItems.add(new FoodItem("Tea", 15, 0));
        menuItems.add(new FoodItem("Coffee", 20, 0));
    }
}
