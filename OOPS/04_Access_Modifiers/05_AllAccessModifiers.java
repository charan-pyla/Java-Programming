class Student {

    // Public variable
    public int a = 10;

    // Private variable
    private int b = 20;

    // Protected variable
    protected int c = 30;

    // Default variable
    int d = 40;

    // Method to access private variable
    public void show() {
        System.out.println(b);
    }
}

class AllAccessModifiers {

    public static void main(String[] args) {

        // Creating an object
        Student s = new Student();

        // Accessing public variable
        System.out.println(s.a);

        // Private variable cannot be accessed directly
        // System.out.println(s.b);

        // Accessing private variable through a method
        s.show();

        // Accessing protected variable
        System.out.println(s.c);

        // Accessing default variable
        System.out.println(s.d);
    }
}
