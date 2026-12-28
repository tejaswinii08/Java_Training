import java.util.Scanner;
class Shape {
    double calculateArea() {
        return 0;
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    double calculateArea() {
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    double calculateArea() {
        return length * breadth;
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}
public class ShapeCalculation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double radius=sc.nextDouble();
        double length=sc.nextDouble();
        double breadth=sc.nextDouble();
        double base=sc.nextDouble();
        double height=sc.nextDouble();
        Shape s1 = new Circle(radius);
        Shape s2 = new Rectangle(length,breadth);
        Shape s3 = new Triangle(base,height);
        double circleArea = s1.calculateArea();
        double rectangleArea = s2.calculateArea();
        double triangleArea = s3.calculateArea();
        System.out.println("Circle Area: " + circleArea);
        System.out.println("Rectangle Area: " + rectangleArea);
        System.out.println("Triangle Area: " + triangleArea);
        if (circleArea > rectangleArea &&
            circleArea > triangleArea) {
            System.out.println("Circle");
        } else if (rectangleArea > circleArea &&
                   rectangleArea > triangleArea) {
            System.out.println("Rectangle");
        } else if (triangleArea > circleArea &&
                   triangleArea > rectangleArea) {
            System.out.println("Triangle");
        } else {
            System.out.println("Two or more shapes have equal highest areas.");
        }
        sc.close();
    }
}