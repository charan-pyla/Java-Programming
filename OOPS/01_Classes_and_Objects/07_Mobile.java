// Creating a class
class Mobile {

    // Instance variable
    String brand = "Samsung";

    public static void main(String[] args) {

        // Creating an object
        Mobile m1 = new Mobile();

        // Displaying original value
        System.out.println("Before: " + m1.brand);

        // Modifying instance variable
        m1.brand = "Apple";

        // Displaying updated value
        System.out.println("After: " + m1.brand);
    }
}
