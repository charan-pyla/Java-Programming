class Student {

    // Private variable
    private int marks = 90;

    // Private method
    private void display() {
        System.out.println("Hello Student");
    }

    // Public method to access private members
    public void show() {
        System.out.println(marks);
        display();
    }
}

class PrivateModifier {

    public static void main(String[] args) {

        Student s = new Student();

        // Direct access is not allowed
        // System.out.println(s.marks);
        // s.display();

        // Accessing through a public method
        s.show();
    }
}
