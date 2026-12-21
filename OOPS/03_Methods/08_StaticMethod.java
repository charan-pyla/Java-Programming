class StaticMethod {

    // Static method belongs to the class
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        // Calling method using class name
        System.out.println(StaticMethod.add(10, 20));
    }
}
