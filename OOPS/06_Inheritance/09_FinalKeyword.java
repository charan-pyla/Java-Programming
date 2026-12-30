// Parent class
class FinalParent {

    // Final variable
    final int number = 100;

    // Final method
    final void display() {
        System.out.println("This is a final method");
    }
}

// Child class
class FinalChild extends FinalParent {

    void show() {
        System.out.println("Number: " + number);

        // Accessing inherited final method
        display();
    }
}

// Main class
public class FinalKeyword {

    public static void main(String[] args) {

        FinalChild obj = new FinalChild();

        obj.show();
    }
}
