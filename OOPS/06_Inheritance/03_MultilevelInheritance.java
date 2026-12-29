// Grandparent class
class Person {

    void eat() {
        System.out.println("Person is eating");
    }
}

// Parent class
class Employee extends Person {

    void work() {
        System.out.println("Employee is working");
    }
}

// Child class
class Manager extends Employee {

    void manage() {
        System.out.println("Manager is managing the team");
    }
}

// Main class
public class MultilevelInheritance {

    public static void main(String[] args) {

        // Creating Manager object
        Manager m = new Manager();

        // Grandparent class method
        m.eat();

        // Parent class method
        m.work();

        // Child class method
        m.manage();
    }
}
