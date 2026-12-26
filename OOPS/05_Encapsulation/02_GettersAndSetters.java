class Student {

    // Private variable
    private int marks;

    // Setter method - sets the value
    public void setMarks(int m) {
        marks = m;
    }

    // Getter method - returns the value
    public int getMarks() {
        return marks;
    }
}

class GettersAndSetters {

    public static void main(String[] args) {

        Student s = new Student();

        // Setting the value
        s.setMarks(90);

        // Getting the value
        System.out.println(s.getMarks());
    }
}
