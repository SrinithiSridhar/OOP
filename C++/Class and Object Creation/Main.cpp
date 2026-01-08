#include <iostream>
using namespace std;

class Payment {
private:
    string pay_method;
    float amount;

public:
    void setMethod(string method) {
        pay_method = method;
    }

    void setAmount(float amt) {
        amount = amt;
    }

    void printDetails() {
        cout << "Payment by: " << pay_method
             << "  Amount: " << amount << endl;
    }
};

int main() {

    // Object creation
    Payment obj1;
    Payment obj2;

    // Object 1
    cout << "Method calling from Obj 1" << endl;
    obj1.setMethod("UPI");
    obj1.setAmount(1250000);
    obj1.printDetails();

    // Object 2
    cout << "Method calling from Obj 2" << endl;
    obj2.setMethod("Cash");
    obj2.setAmount(1250000);
    obj2.printDetails();

    return 0;
}
