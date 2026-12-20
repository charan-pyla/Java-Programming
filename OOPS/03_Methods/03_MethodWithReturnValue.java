class MethodWithReturnValue {

    // Method that returns an integer value
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        // Calling method and storing returned value
        int result = add(10, 20);

        // Printing the result
        System.out.println(result);
    }
}
