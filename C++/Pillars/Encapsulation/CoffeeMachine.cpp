#include <iostream>
using namespace std;

class CoffeeMachine {
private:
    bool waterHeated;   // private variable
    bool coffeeBrewed;  // private variable

public:
    // Constructor to initialize variables
    CoffeeMachine() {
        waterHeated = false;
        coffeeBrewed = false;
    }

    // Method to heat water
    void heatWater() {
        waterHeated = true;
        cout << "Water is heated." << endl;
    }

    // Method to brew coffee
    void brewCoffee() {
        if (waterHeated) {
            coffeeBrewed = true;
            cout << "Coffee is brewed." << endl;
        } else {
            cout << "Water is not heated. Please heat water first." << endl;
        }
    }

    // Method to serve coffee
    void serveCoffee() {
        if (coffeeBrewed) {
            cout << "Serving the coffee." << endl;
        } else {
            cout << "Coffee is not brewed. Please brew the coffee first." << endl;
        }
    }
};