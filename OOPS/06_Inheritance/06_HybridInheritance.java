// Parent class
class Person {

    void eat() {
        System.out.println("Person is eating");
    }
}

// First interface
interface Student {

    void study();
}

// Second interface
interface Player {

    void play();
}

// Child class
class CollegeStudent extends Person
        implements Student, Player {

    public void study() {
        System.out.println("Student is studying");
    }

    public void play() {
        System.out.println("Student is playing");
    }
}

// Main class
public class HybridInheritance {

    public static void main(String[] args) {

        // Creating child object
        CollegeStudent s = new CollegeStudent();

        s.eat();
        s.study();
        s.play();
    }
}
