class Student {

    String name;
    int age;

    // Basic Constructor
    Student() {
        name = "Rahul";
        age = 20;
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);
    }
}
