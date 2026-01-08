
#include <iostream>
using namespace std;

class User {
public:
    void login() {
        cout << "User logged in" << endl;
    }
};

class Customer : public User {
public:
    void placeOrder() {
        cout << "Order placed successfully" << endl;
    }
};

int main() {
    Customer c;
    c.login();
    c.placeOrder();
    return 0;
}
