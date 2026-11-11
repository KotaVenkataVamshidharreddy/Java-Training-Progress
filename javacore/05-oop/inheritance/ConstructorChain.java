// Demonstrates inheritance with a Constructor Chain example.
public class ConstructorChain {
    static class Person {
        Person(String name) {
            System.out.println("Person constructor: " + name);
        }
    }
    static class Student extends Person {
        Student(String name) {
            super(name);
            System.out.println("Student constructor");
        }
    }
    public static void main(String[] args) {
        new Student("Ari");
    }
}
