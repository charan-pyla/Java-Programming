// Parent class
class Computer {

    void process() {
        System.out.println("Computer processes data");
    }
}

// Child class
class Laptop extends Computer {

    void portable() {
        System.out.println("Laptop is portable");
    }
}

// Main class
public class IsARelationship {

    public static void main(String[] args) {

        Laptop l = new Laptop();

        // Inherited method
        l.process();

        // Child class method
        l.portable();

        // Checking IS-A relationship
        System.out.println(l instanceof Computer);
    }
}
