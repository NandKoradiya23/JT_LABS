package Lab3;

interface Shape {

    double area();

    double perimeter();

    void display();
}

public class Rectangle {
     double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }

    public void display() {
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Area = " + area());
        System.out.println("Perimeter = " + perimeter());
    }
}
