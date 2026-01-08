
#include <iostream>
using namespace std;

class Payment {
public:
    virtual void pay() {
        cout << "Generic payment" << endl;
    }
};

class UPIPayment : public Payment {
public:
    void pay() override {
        cout << "Paid using UPI" << endl;
    }
};

class CardPayment : public Payment {
public:
    void pay() override {
        cout << "Paid using Card" << endl;
    }
};

int main() {
    Payment* p;

    p = new UPIPayment();
    p->pay();

    p = new CardPayment();
    p->pay();

    return 0;
}
