class FoodOrder {
    String itemName;
    int quantity;
    double price;

    // Constructor 1: Only item name
    FoodOrder(String itemName) {
        this.itemName = itemName;
        this.quantity = 1;   // default quantity
        this.price = 0.0;
    }

    // Constructor 2: Item name and quantity
    FoodOrder(String itemName, int quantity) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = 0.0;
    }

    // Constructor 3: Item name, quantity, and price
    FoodOrder(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println(itemName + " \n Qty: " + quantity + " \n Price: " + price);
        System.out.println();
    }
}
