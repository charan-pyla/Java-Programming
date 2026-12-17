// Creating a class
class Laptop {

    // Instance variable
    String brand;

    public static void main(String[] args) {

        // First object
        Laptop l1 = new Laptop();
        l1.brand = "HP";

        // Second object
        Laptop l2 = new Laptop();
        l2.brand = "Dell";

        // Displaying values
        System.out.println(l1.brand);
        System.out.println(l2.brand);
    }
}
