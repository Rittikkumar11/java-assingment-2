abstract class Shape {

abstract void calculateArea();
abstract void calculatePerimeter();
}

class Circle extends Shape {
int radius = 5;

void calculateArea() {
double area = 3.14 * radius * radius;
System.out.println("Circle Area: " + area);
}

void calculatePerimeter() {
double perimeter = 2 * 3.14 * radius;
System.out.println("Circle Perimeter: " + perimeter);
}
}

class Rectangle extends Shape {
int length = 10;
int breadth = 5;
 
   void calculateArea() {
double area = length * breadth;
System.out.println("Rectangle Area: " + area);
}

void calculatePerimeter() {
double perimeter = 2 * (length + breadth);
System.out.println("Rectangle Perimeter: " + perimeter);
}
}

class Triangle extends Shape {
int base = 6;
int height = 4;
int side1 = 5;
int side2 = 5;
int side3 = 6;

void calculateArea() {
double area = 0.5 * base * height;
System.out.println("Triangle Area: " + area);
}

void calculatePerimeter() {
double perimeter = side1 + side2 + side3;
System.out.println("Triangle Perimeter: " + perimeter);
}
}

class ShapesCalculation {
public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();
        Triangle t = new Triangle();

        c.calculateArea();
        c.calculatePerimeter();

        r.calculateArea();
        r.calculatePerimeter();

        t.calculateArea();
        t.calculatePerimeter();
}
}