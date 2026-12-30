// Parent class
class CompanyEmployee {

    String name;
    int salary;

    // Parent constructor
    CompanyEmployee(String name, int salary) {

        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Child class
class Developer extends CompanyEmployee {

    String language;

    // Child constructor
    Developer(String name, int salary, String language) {

        // Calling parent constructor
        super(name, salary);

        this.language = language;
    }

    void displayLanguage() {

        System.out.println("Programming Language: " + language);
    }
}

// Main class
public class EmployeeInheritance {

    public static void main(String[] args) {

        Developer d = new Developer("Charan", 50000, "Java");

        // Inherited method
        d.displayDetails();

        // Child class method
        d.displayLanguage();
    }
}
