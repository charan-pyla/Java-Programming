// Creating a class
class Cricket {

    // Instance variable
    String player;

    public static void main(String[] args) {

        // First object
        Cricket c1 = new Cricket();
        c1.player = "Virat Kohli";

        // Second object
        Cricket c2 = new Cricket();
        c2.player = "Rohit Sharma";

        // Third object
        Cricket c3 = new Cricket();
        c3.player = "MS Dhoni";

        // Displaying player names
        System.out.println(c1.player);
        System.out.println(c2.player);
        System.out.println(c3.player);
    }
}
