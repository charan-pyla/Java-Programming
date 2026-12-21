class Student {

    // Instance variable
    String name;

    // Non-static method belongs to an object
    void display() {
        System.out.println(name);
    }

    public static void main(String[] args) {

        // Creating first object
        Student s1 = new Student();
        s1.name = "Charan";

        // Creating second object
        Student s2 = new Student();
        s2.name = "Rahul";

        // Calling method using objects
        s1.display();
        s2.display();
    }
}
