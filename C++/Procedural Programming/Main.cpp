#include <iostream>
using namespace std;

class Main{
public:
    static int mark;

    static void check_result() {
        if (mark > 50)
            cout << "Pass" << endl;
        else
            cout << "Fail" << endl;
    }
};

int Main::mark = 50;

int main() {
    Main::check_result();
    return 0;
}


