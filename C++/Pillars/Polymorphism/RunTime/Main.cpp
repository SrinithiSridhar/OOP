#include <iostream>
using namespace std;

// Superclass
class Payment {
public:
    virtual void pay(double amount) {
        cout << "Paying Rs" << amount << " using generic payment method." << endl;
    }
};

// Subclass 1
class CreditCardPayment : public Payment {
public:
    void pay(double amount) override {
        cout << "Paying Rs" << amount << " using Credit Card." << endl;
    }
};

// Subclass 2
class PayPalPayment : public Payment {
public:
    void pay(double amount) override {
        cout << "Paying Rs" << amount << " using PayPal." << endl;
    }
};

// Subclass 3
class CryptoPayment : public Payment {
public:
    void pay(double amount) override {
        cout << "Paying Rs" << amount << " using Cryptocurrency." << endl;
    }
};

int main() {
    Payment* myPayment;

    myPayment = new CreditCardPayment();
    myPayment->pay(100.50);

    myPayment = new PayPalPayment();
    myPayment->pay(75.25);

    myPayment = new CryptoPayment();
    myPayment->pay(250);

    return 0;
}