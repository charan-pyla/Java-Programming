// Parent class
class Parent {

    void display() {
        System.out.println("This is the parent class");
    }
}

// Child class
class Child extends Parent {

    void display() {

        // Calling parent class method
        super.display();

        System.out.println("This is the child class");
    }
}

// Main class
public class SuperKeyword {

    public static void main(String[] args) {

        // Creating child class object
        Child c = new Child();

        // Calling child class method
        c.display();
    }
}
