class Employee {

    // Private variable
    private String name;

    // Setter using this keyword
    public void setName(String name) {
        this.name = name;
    }

    // Getter method
    public String getName() {
        return name;
    }
}

class ThisKeyword {

    public static void main(String[] args) {

        Employee e = new Employee();

        e.setName("Charan");

        System.out.println(e.getName());
    }
}
