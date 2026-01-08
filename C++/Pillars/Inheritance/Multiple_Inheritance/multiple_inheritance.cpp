
#include <iostream>
using namespace std;

class Camera {
public:
    void takePhoto() {
        cout << "Photo taken" << endl;
    }
};

class GPS {
public:
    void locate() {
        cout << "Location tracked" << endl;
    }
};

class SmartDrone : public Camera, public GPS {
};

int main() {
    SmartDrone d;
    d.takePhoto();
    d.locate();
    return 0;
}
