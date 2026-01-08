
#include <iostream>
using namespace std;

class Employee {
public:
    void work() {
        cout << "Employee working" << endl;
    }
};

class Developer : public Employee {
public:
    void code() {
        cout << "Writing code" << endl;
    }
};

class Manager : public Employee {
public:
    void manage() {
        cout << "Managing team" << endl;
    }
};

class TechLead : public Developer, public Manager {
};

int main() {
    TechLead t;
    t.code();
    t.manage();
    return 0;
}
