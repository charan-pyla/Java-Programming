class Type4 {

    // No parameters but returns result
    static int add() {
        int a = 10;
        int b = 20;
        return a + b;
    }

    public static void main(String[] args) {
        // Receiving the returned value
        int result = add();

        System.out.println(result);
    }
}
