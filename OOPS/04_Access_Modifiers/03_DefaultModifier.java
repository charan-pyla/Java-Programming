class Student {

    // Default variable
    int marks = 90;

    // Default method
    void display() {
        System.out.println("Hello Student");
    }
}

class DefaultModifier {

    public static void main(String[] args) {

        // Creating an object
        Student s = new Student();

        // Accessing default variable
        System.out.println(s.marks);

        // Accessing default method
        s.display();
    }
}
