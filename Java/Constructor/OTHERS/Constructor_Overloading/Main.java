
public class Main {
    public static void main(String[] args) {
        FoodOrder o1 = new FoodOrder("Burger");
        FoodOrder o2 = new FoodOrder("Pizza", 2);
        FoodOrder o3 = new FoodOrder("Pasta", 3, 240.0);

        o1.display();
        o2.display();
        o3.display();
    }
}
