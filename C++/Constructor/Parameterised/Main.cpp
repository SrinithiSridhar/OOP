#include <iostream>
using namespace std;

class Bank {
private:
    string acc_name;
    float amount;

public:
    // Parameterized Constructor
    Bank(string name, float amt) {
        acc_name = name;
        amount = amt;
    }

    void BankBalance() {
        cout << "Account Holder name is " << acc_name << endl;
        cout << "Bank Balance " << amount << endl;
    }
};

int main() {
    // Object Creation
    Bank obj1("Srinithi", 20000);
    Bank obj2("Srinesh", 25000);

    obj1.BankBalance();
    cout << endl;
    obj2.BankBalance();

    return 0;
}
