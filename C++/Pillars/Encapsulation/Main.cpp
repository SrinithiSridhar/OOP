#include <iostream>
using namespace std;

class CoffeeMachine;
int main() {
    CoffeeMachine coffeeMachine;

    // Simulating coffee-making process
    coffeeMachine.heatWater();
    coffeeMachine.brewCoffee();
    coffeeMachine.serveCoffee();

    return 0;
}