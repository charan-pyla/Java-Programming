class Student {

    // Protected variable
    protected int marks = 90;

    // Protected method
    protected void display() {
        System.out.println("Hello Student");
    }
}

// Child class inherits Student class
class Result extends Student {

    void show() {

        // Accessing protected variable
        System.out.println(marks);

        // Accessing protected method
        display();
    }
}

class ProtectedModifier {

    public static void main(String[] args) {

        // Creating child class object
        Result r = new Result();

        r.show();
    }
}
