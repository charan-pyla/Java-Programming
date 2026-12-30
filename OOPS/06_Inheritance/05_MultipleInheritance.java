// First interface
interface Father {

    void work();
}

// Second interface
interface Mother {

    void cook();
}

// Child implements both interfaces
class Child implements Father, Mother {

    public void work() {
        System.out.println("Working");
    }

    public void cook() {
        System.out.println("Cooking");
    }
}

// Main class
public class MultipleInheritance {

    public static void main(String[] args) {

        // Creating child object
        Child c = new Child();

        c.work();
        c.cook();
    }
}
