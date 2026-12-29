// Parent class
class Shape {

    void display() {
        System.out.println("This is a shape");
    }
}

// First child class
class Circle extends Shape {

    void drawCircle() {
        System.out.println("Drawing a circle");
    }
}

// Second child class
class Rectangle extends Shape {

    void drawRectangle() {
        System.out.println("Drawing a rectangle");
    }
}

// Main class
public class HierarchicalInheritance {

    public static void main(String[] args) {

        // Creating Circle object
        Circle c = new Circle();

        c.display();      // Parent method
        c.drawCircle();   // Child method

        // Creating Rectangle object
        Rectangle r = new Rectangle();

        r.display();        // Parent method
        r.drawRectangle();  // Child method
    }
}
