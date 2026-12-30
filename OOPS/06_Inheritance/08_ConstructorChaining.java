// Parent class
class ParentConstructor {

    ParentConstructor() {
        System.out.println("Parent constructor called");
    }
}

// Child class
class ChildConstructor extends ParentConstructor {

    ChildConstructor() {

        // Calling parent constructor
        super();

        System.out.println("Child constructor called");
    }
}

// Main class
public class ConstructorChaining {

    public static void main(String[] args) {

        // Creating child object
        ChildConstructor c = new ChildConstructor();
    }
}
