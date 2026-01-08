class CoffeeMachine{
    private boolean waterHeated; // private variable
    private boolean coffeeBrewed; // private variable

    // Method to heat water
    public void heatWater() {
        waterHeated = true;
        System.out.println("Water is heated.");
    }

    // Method to brew coffee
    public void brewCoffee() {
        if (waterHeated) {
            coffeeBrewed = true;
            System.out.println("Coffee is brewed.");
        } else {
            System.out.println("Water is not heated. Please heat water first.");
        }
    }

    // Method to serve coffee
    public void serveCoffee() {
        if (coffeeBrewed) {
            System.out.println("Serving the coffee.");
        } else {
            System.out.println("Coffee is not brewed. Please brew the coffee first.");
        }
    }
}

