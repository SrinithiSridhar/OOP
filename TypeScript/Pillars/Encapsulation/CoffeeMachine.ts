class CoffeeMachine {
    private waterHeated: boolean;
    private coffeeBrewed: boolean;

    constructor() {
        this.waterHeated = false;
        this.coffeeBrewed = false;
    }

    // Method to heat water
    heatWater(): void {
        this.waterHeated = true;
        console.log("Water is heated.");
    }

    // Method to brew coffee
    brewCoffee(): void {
        if (this.waterHeated) {
            this.coffeeBrewed = true;
            console.log("Coffee is brewed.");
        } else {
            console.log("Water is not heated. Please heat water first.");
        }
    }

    // Method to serve coffee
    serveCoffee(): void {
        if (this.coffeeBrewed) {
            console.log("Serving the coffee.");
        } else {
            console.log("Coffee is not brewed. Please brew the coffee first.");
        }
    }
}

// Main
const coffeeMachine = new CoffeeMachine();

// Simulating coffee-making process
coffeeMachine.heatWater();
coffeeMachine.brewCoffee();
coffeeMachine.serveCoffee();
