abstract class Shape {
    protected color: string;

    // Constructor
    constructor(color: string) {
        console.log("Shape constructor called");
        this.color = color;
    }

    // Abstract methods
    abstract area(): number;
    abstract toString(): string;

    // Concrete method
    getColor(): string {
        return this.color;
    }
}

class Circle extends Shape {
    private radius: number;

    constructor(color: string, radius: number) {
        super(color); // Call Shape constructor
        console.log("Circle constructor called");
        this.radius = radius;
    }

    area(): number {
        return Math.PI * Math.pow(this.radius, 2);
    }

    toString(): string {
        return `Circle color is ${this.getColor()} and area is : ${this.area()}`;
    }
}

class Rectangle extends Shape {
    private length: number;
    private width: number;

    constructor(color: string, length: number, width: number) {
        super(color); // Call Shape constructor
        console.log("Rectangle constructor called");
        this.length = length;
        this.width = width;
    }

    area(): number {
        return this.length * this.width;
    }

    toString(): string {
        return `Rectangle color is ${this.getColor()} and area is : ${this.area()}`;
    }
}

// Main
let s1: Shape = new Circle("Red", 2.2);
let s2: Shape = new Rectangle("Yellow", 2, 4);

console.log(s1.toString());
console.log(s2.toString());
