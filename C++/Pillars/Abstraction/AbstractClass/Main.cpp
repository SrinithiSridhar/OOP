#include <iostream>
#include <cmath>
#include <string>
using namespace std;

// Abstract class
class Shape {
protected:
    string color;

public:
    // Constructor
    Shape(string color) {
        cout << "Shape constructor called" << endl;
        this->color = color;
    }

    // Pure virtual methods
    virtual double area() = 0;
    virtual string toString() = 0;

    // Concrete method
    string getColor() {
        return color;
    }
};

// Circle class
class Circle : public Shape {
private:
    double radius;

public:
    Circle(string color, double radius) : Shape(color) {
        cout << "Circle constructor called" << endl;
        this->radius = radius;
    }

    double area() override {
        return M_PI * pow(radius, 2);
    }

    string toString() override {
        return "Circle color is " + getColor() +
               " and area is : " + to_string(area());
    }
};

// Rectangle class
class Rectangle : public Shape {
private:
    double length;
    double width;

public:
    Rectangle(string color, double length, double width)
        : Shape(color) {
        cout << "Rectangle constructor called" << endl;
        this->length = length;
        this->width = width;
    }

    double area() override {
        return length * width;
    }

    string toString() override {
        return "Rectangle color is " + getColor() +
               " and area is : " + to_string(area());
    }
};

// Main function
int main() {
    Shape* s1 = new Circle("Red", 2.2);
    Shape* s2 = new Rectangle("Yellow", 2, 4);

    cout << s1->toString() << endl;
    cout << s2->toString() << endl;

    return 0;
}
