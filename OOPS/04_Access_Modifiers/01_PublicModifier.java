class Student {

    // Public variable
    public int marks = 90;

    // Public method
    public void display() {
        System.out.println("Hello Student");
    }
}

class PublicModifier {

    public static void main(String[] args) {

        // Creating an object
        Student s = new Student();

        // Accessing public variable
        System.out.println(s.marks);

        // Accessing public method
        s.display();
    }
}
