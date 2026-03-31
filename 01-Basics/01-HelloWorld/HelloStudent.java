// HelloStudent.java — 01-Basics/01-HelloWorld
// Concept: Classes, constructors, and instance methods
// Module: 01-Basics
//
// Demonstrates creating a simple class with fields, a constructor,
// and a method — the building blocks of every Java program.

public class HelloStudent {

    // Instance fields — each object gets its own copy of these
    private String name;
    private int age;

    // Default constructor — called when no arguments are provided
    public HelloStudent() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor — initializes fields from arguments
    public HelloStudent(String name, int age) {
        this.name = name;  // 'this.name' refers to the field; 'name' is the parameter
        this.age = age;
    }

    // Instance method — behaviour that belongs to each object
    public void greet() {
        // String concatenation builds the greeting at runtime
        System.out.println("Hello! My name is " + name + " and I am " + age + " years old.");
    }

    // Getter — provides read-only access to the private field
    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        // Create two separate objects from the same class blueprint
        HelloStudent student1 = new HelloStudent();              // uses default constructor
        HelloStudent student2 = new HelloStudent("Alice", 20);  // uses parameterized constructor

        student1.greet();  // prints: Hello! My name is Unknown and I am 0 years old.
        student2.greet();  // prints: Hello! My name is Alice and I am 20 years old.

        // Each object is independent — changing one does not affect the other
        System.out.println("Student 1 name: " + student1.getName());
        System.out.println("Student 2 name: " + student2.getName());
    }
}
