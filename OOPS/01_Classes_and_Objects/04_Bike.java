// Creating a class
class Bike {

    // Instance variable
    String brand;

    public static void main(String[] args) {

        // Creating first object
        Bike b1 = new Bike();
        b1.brand = "Royal Enfield";

        // Creating second object
        Bike b2 = new Bike();
        b2.brand = "KTM";

        // Creating third object
        Bike b3 = new Bike();
        b3.brand = "Yamaha";

        // Displaying bike brands
        System.out.println(b1.brand);
        System.out.println(b2.brand);
        System.out.println(b3.brand);
    }
}
