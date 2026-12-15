// Creating a class named Student
class Student {

    // Instance variables
    String name = "Raj";
    int age = 21;

    // Creating a method to display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Main method - program execution starts here
    public static void main(String[] args) {

        // Creating an object of Student class
        Student s1 = new Student();

        // Calling the display method using object
        s1.display();
    }
}
