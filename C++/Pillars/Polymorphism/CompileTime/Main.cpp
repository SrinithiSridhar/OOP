#include <iostream>
#include <string>
using namespace std;

class SmartHome {
public:
    // Turn on a single device
    void turnOn(string device) {
        cout << device << " is turned ON!" << endl;
    }

    // Turn on multiple devices
    void turnOn(string device1, string device2) {
        cout << device1 << " and " << device2 << " are turned ON!" << endl;
    }

    // Turn on device for specific hours
    void turnOn(string device, int hours) {
        cout << device << " is turned ON for " << hours << " hours!" << endl;
    }
};

int main() {
    SmartHome home;

    home.turnOn("Light");
    home.turnOn("Fan", "Heater");
    home.turnOn("AC", 5);

    return 0;
}
