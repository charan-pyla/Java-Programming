class StudentDetails {

    // Private variables
    private String name;
    private int rollNo;
    private int marks;

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for roll number
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    // Setter for marks
    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for roll number
    public int getRollNo() {
        return rollNo;
    }

    // Getter for marks
    public int getMarks() {
        return marks;
    }
}

class MultipleVariables {

    public static void main(String[] args) {

        // Creating an object
        StudentDetails s = new StudentDetails();

        // Setting values
        s.setName("Charan");
        s.setRollNo(101);
        s.setMarks(90);

        // Getting and displaying values
        System.out.println("Name: " + s.getName());
        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Marks: " + s.getMarks());
    }
}
