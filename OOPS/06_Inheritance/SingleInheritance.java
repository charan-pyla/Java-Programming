// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

// Child class
class Car extends Vehicle {

    void drive() {
        System.out.println("Car is moving");
    }
}

// Main class
public class SingleInheritance {

    public static void main(String[] args) {

        // Creating child class object
        Car c = new Car();

        // Calling parent class method
        c.start();

        // Calling child class method
        c.drive();
    }
}
