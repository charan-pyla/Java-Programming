class Student {

    // Private data
    private int age = 18;

    // Method to display private data
    public void show() {
        System.out.println(age);
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.show();
    }
}
