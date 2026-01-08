#include <iostream>
using namespace std;

class Number {
public:
    int num1;
    string str;

    // Default constructor (compiler-generated)
    Number() {
        // no initialization
    }
};

int main() {
    Number obj;
    cout << "Value of num1 : " << obj.num1 << endl;
    cout << "Value of str : " << obj.str << endl;

    return 0;
}


