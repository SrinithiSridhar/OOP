
#include <iostream>
using namespace std;

class Account {
public:
    void openAccount() {
        cout << "Account opened" << endl;
    }
};

class PremiumAccount : public Account {
public:
    void cashback() {
        cout << "Cashback applied" << endl;
    }
};

class VIPAccount : public PremiumAccount {
public:
    void prioritySupport() {
        cout << "Priority support enabled" << endl;
    }
};

int main() {
    VIPAccount vip;
    vip.openAccount();
    vip.cashback();
    vip.prioritySupport();
    return 0;
}
